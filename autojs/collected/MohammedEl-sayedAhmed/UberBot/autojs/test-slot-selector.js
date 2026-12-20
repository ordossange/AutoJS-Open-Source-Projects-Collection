/**
 * test-slot-selector.js — Tests for slot-selector.js
 *
 * Run with Node.js: node autojs/test-slot-selector.js
 * Tests selectSlot with preferred available, fallback, no slots, single slot.
 */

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

// Suppress log output during tests
var logger = require("./log.js");
var originalLog = logger.log;
var logCalls = [];
logger.log = function (level, mod, msg) {
    logCalls.push({ level: level, module: mod, message: msg });
};

var slotSelector = require("./slot-selector.js");

function resetLogs() {
    logCalls = [];
}

// ========================================
// Test 5.1: selectSlot with preferred time available
// ========================================
console.log("\n--- Test 5.1: Preferred time available ---");
resetLogs();

var result = slotSelector.selectSlot("08:00", ["07:30", "08:00", "08:30", "17:00"], "Sun");
assert(result.success === true, "success is true");
assert(result.data.selectedTime === "08:00", "selectedTime is 08:00");
assert(result.data.fallback === false, "fallback is false");
assert(result.data.preferredTime === undefined, "preferredTime is not set on exact match");
assert(logCalls.length === 0, "no logs emitted on exact match");

// ========================================
// Test 5.2: selectSlot with preferred unavailable — returns earliest, fallback true
// ========================================
console.log("\n--- Test 5.2: Preferred unavailable, fallback to earliest ---");
resetLogs();

result = slotSelector.selectSlot("08:00", ["09:00", "07:30", "10:00"], "Mon");
assert(result.success === true, "success is true");
assert(result.data.selectedTime === "07:30", "selectedTime is earliest (07:30)");
assert(result.data.fallback === true, "fallback is true");
assert(result.data.preferredTime === "08:00", "preferredTime is 08:00");
assert(logCalls.length === 1, "one WARN log emitted");
assert(logCalls[0].level === "WARN", "log level is WARN");
assert(logCalls[0].message.indexOf("08:00") !== -1, "log mentions preferred time");
assert(logCalls[0].message.indexOf("07:30") !== -1, "log mentions fallback time");

// ========================================
// Test 5.3: selectSlot with no slots — returns error
// ========================================
console.log("\n--- Test 5.3: No slots available ---");
resetLogs();

result = slotSelector.selectSlot("08:00", [], "Tue");
assert(result.success === false, "success is false");
assert(result.error === "No slots available for Tue", "error message matches");
assert(logCalls.length === 1, "one ERROR log emitted");
assert(logCalls[0].level === "ERROR", "log level is ERROR");

// Test with null slots
resetLogs();
result = slotSelector.selectSlot("08:00", null, "Wed");
assert(result.success === false, "success is false with null");
assert(result.error === "No slots available for Wed", "error message for null slots");

// Test with undefined slots
resetLogs();
result = slotSelector.selectSlot("08:00", undefined, "Thu");
assert(result.success === false, "success is false with undefined");
assert(result.error === "No slots available for Thu", "error message for undefined slots");

// ========================================
// Test 5.4: selectSlot with single slot available
// ========================================
console.log("\n--- Test 5.4: Single slot available ---");

// Single slot matches preferred
resetLogs();
result = slotSelector.selectSlot("08:00", ["08:00"], "Sun");
assert(result.success === true, "success with single matching slot");
assert(result.data.selectedTime === "08:00", "selectedTime is the single slot");
assert(result.data.fallback === false, "fallback is false for exact match");

// Single slot doesn't match preferred
resetLogs();
result = slotSelector.selectSlot("08:00", ["09:00"], "Sun");
assert(result.success === true, "success with single non-matching slot");
assert(result.data.selectedTime === "09:00", "selectedTime is the only available slot");
assert(result.data.fallback === true, "fallback is true");
assert(result.data.preferredTime === "08:00", "preferredTime preserved");

// Test with missing day parameter
resetLogs();
result = slotSelector.selectSlot("08:00", [], undefined);
assert(result.error === "No slots available for unknown", "defaults to 'unknown' day label");

// ========================================
// Summary
// ========================================
console.log("\n========================================");
console.log("Slot Selector Tests: " + passed + " passed, " + failed + " failed");
console.log("========================================");

// Restore logger
logger.log = originalLog;

if (failed > 0) {
    process.exit(1);
}

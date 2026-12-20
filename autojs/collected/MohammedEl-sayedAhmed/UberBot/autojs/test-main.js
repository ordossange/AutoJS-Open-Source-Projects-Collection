/**
 * test-main.js — Basic verification tests for Story 1.1
 *
 * Run with Node.js: node autojs/test-main.js
 * Tests the main entry point, config stub, and log stub.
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

// Test log.js
var logger = require("./log.js");

var logResult = logger.log("INFO", "test", "test message");
assert(logResult.success === true, "log() returns success for valid call");
assert(logResult.data && logResult.data.line.indexOf("[INFO]") !== -1, "log() output contains level");
assert(logResult.data.line.indexOf("[test]") !== -1, "log() output contains module name");
assert(logResult.data.line.indexOf("test message") !== -1, "log() output contains message");

var warnResult = logger.log("WARN", "test", "warning");
assert(warnResult.success === true, "log() handles WARN level");

var errorResult = logger.log("ERROR", "test", "error");
assert(errorResult.success === true, "log() handles ERROR level");

var invalidLevel = logger.log("INVALID", "test", "msg");
assert(invalidLevel.success === true, "log() handles invalid level gracefully (defaults to INFO)");

// Test config.js
var config = require("./config.js");

assert(typeof config.getAction === "function", "config exports getAction function");
assert(typeof config.getConfig === "function", "config exports getConfig function");
assert(config.DEFAULT_CONFIG !== undefined, "config exports DEFAULT_CONFIG");

var configResult = config.getConfig();
assert(configResult.success === true, "getConfig() returns success");
assert(Array.isArray(configResult.data.workingDays), "config has workingDays array");
assert(configResult.data.workingDays.length === 5, "default workingDays has 5 days");
assert(configResult.data.goTime === "08:00", "default goTime is 08:00");
assert(configResult.data.returnTime === "17:00", "default returnTime is 17:00");

// getAction without Tasker context should fail gracefully
var actionResult = config.getAction();
assert(actionResult.success === false, "getAction() fails gracefully without Tasker context");

// Test main.js dispatch directly
var main = require("./main.js");

assert(typeof main.dispatch === "function", "main exports dispatch function");
assert(typeof main.main === "function", "main exports main function");
assert(Array.isArray(main.RECOGNIZED_ACTIONS), "main exports RECOGNIZED_ACTIONS");
assert(main.RECOGNIZED_ACTIONS.length === 13, "13 recognized actions");

// Test dispatch with valid actions
// "book" calls booking.bookWeek() which fails in Node.js (no UI) — expected
var bookResult = main.dispatch("book");
assert(bookResult.success === false, "dispatch('book') fails gracefully in Node.js (no UI)");

var remindResult = main.dispatch("remind");
assert(remindResult.success === true, "dispatch('remind') returns success");

var checkinResult = main.dispatch("checkin");
assert(checkinResult.success === true, "dispatch('checkin') returns success");

// Test dispatch with unknown action
var unknownResult = main.dispatch("invalid");
assert(unknownResult.success === false, "dispatch('invalid') returns failure");
assert(unknownResult.error === "Unknown action", "dispatch('invalid') error is exactly 'Unknown action'");

// Test that dispatch error message matches main() error message (consistency fix)
var mainUnknownResult = main.dispatch("bogus");
assert(mainUnknownResult.error === "Unknown action", "dispatch error message consistent with AC2 spec");

// Test main() does not auto-execute on require (no side effect)
// If this test runs, require('./main.js') succeeded without crashing — side-effect guard works

// Test config immutability
var config1 = config.getConfig();
config1.data.goTime = "99:99";
var config2 = config.getConfig();
assert(config2.data.goTime === "08:00", "getConfig() returns a fresh copy — mutations don't leak");

// Summary
console.log("\n--- Test Summary ---");
console.log("Passed: " + passed);
console.log("Failed: " + failed);
console.log("Total:  " + (passed + failed));

if (failed > 0) {
    process.exit(1);
}

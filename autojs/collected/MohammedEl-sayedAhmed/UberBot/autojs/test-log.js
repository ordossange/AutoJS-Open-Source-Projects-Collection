/**
 * test-log.js — Tests for Story 1.3: File-Based Logging with Automatic Rotation
 *
 * Run with Node.js: node autojs/test-log.js
 * Tests file writing, log format, rotation, silent failure, edge cases, and backward compat.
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

var TEST_LOG_DIR = path.join(__dirname, "_test_logs");

function freshLogger() {
    delete require.cache[require.resolve("./log.js")];
    var logger = require("./log.js");
    logger._setLogDir(TEST_LOG_DIR);
    logger._resetRotationDate();
    return logger;
}

function cleanTestDir() {
    if (fs.existsSync(TEST_LOG_DIR)) {
        var files = fs.readdirSync(TEST_LOG_DIR);
        for (var i = 0; i < files.length; i++) {
            fs.unlinkSync(path.join(TEST_LOG_DIR, files[i]));
        }
        fs.rmdirSync(TEST_LOG_DIR);
    }
}

function readLogFile(filename) {
    var filePath = path.join(TEST_LOG_DIR, filename);
    if (!fs.existsSync(filePath)) { return null; }
    return fs.readFileSync(filePath, "utf8");
}

function listLogFiles() {
    if (!fs.existsSync(TEST_LOG_DIR)) { return []; }
    return fs.readdirSync(TEST_LOG_DIR);
}

function createOldLogFile(daysAgo) {
    if (!fs.existsSync(TEST_LOG_DIR)) {
        fs.mkdirSync(TEST_LOG_DIR, { recursive: true });
    }
    var d = new Date();
    d.setDate(d.getDate() - daysAgo);
    var pad = function (n) { return n < 10 ? "0" + n : "" + n; };
    var dateStr = d.getFullYear() + "-" + pad(d.getMonth() + 1) + "-" + pad(d.getDate());
    var filename = "booking-" + dateStr + ".log";
    fs.writeFileSync(path.join(TEST_LOG_DIR, filename), "old log entry\n", "utf8");
    return filename;
}

// Capture console.log output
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

// =====================
// Test Suite
// =====================

console.log("=== test-log.js: Story 1.3 Tests ===\n");

// --- 5.1: Test file creation and append ---
console.log("--- 5.1: File creation and append ---");
(function () {
    cleanTestDir();
    var logger = freshLogger();

    var result = logger.log("INFO", "test", "hello world");
    assert(result.success === true, "log() returns success");

    var files = listLogFiles();
    assert(files.length === 1, "One log file created after first log call");
    assert(files[0].indexOf("booking-") === 0, "Log file has booking- prefix");
    assert(files[0].indexOf(".log") !== -1, "Log file has .log extension");

    var content = readLogFile(files[0]);
    assert(content !== null, "Log file is readable");
    assert(content.indexOf("hello world") !== -1, "Log file contains the message");

    // Second log appends to same file
    logger.log("WARN", "test", "second message");
    var content2 = readLogFile(files[0]);
    assert(content2.indexOf("hello world") !== -1, "First message still present after second log");
    assert(content2.indexOf("second message") !== -1, "Second message appended to same file");

    var lines = content2.trim().split("\n");
    assert(lines.length === 2, "File has exactly 2 lines after 2 log calls");

    cleanTestDir();
})();

// --- 5.2: Test log format ---
console.log("\n--- 5.2: Log format ---");
(function () {
    cleanTestDir();
    var logger = freshLogger();

    var result = logger.log("INFO", "booking", "test format");
    var line = result.data.line;

    // Format: [YYYY-MM-DD HH:MM:SS] [LEVEL] [module] message
    var formatRegex = /^\[\d{4}-\d{2}-\d{2} \d{2}:\d{2}:\d{2}\] \[INFO\] \[booking\] test format$/;
    assert(formatRegex.test(line), "Log format matches [YYYY-MM-DD HH:MM:SS] [LEVEL] [module] message");

    // Verify it's also written to file in the same format
    var files = listLogFiles();
    var content = readLogFile(files[0]);
    assert(formatRegex.test(content.trim()), "File content matches expected format");

    // Test WARN format
    var warnResult = logger.log("WARN", "config", "warning msg");
    assert(warnResult.data.line.indexOf("[WARN]") !== -1, "WARN level appears in formatted line");
    assert(warnResult.data.line.indexOf("[config]") !== -1, "Module name appears in formatted line");

    // Test ERROR format
    var errorResult = logger.log("ERROR", "main", "error msg");
    assert(errorResult.data.line.indexOf("[ERROR]") !== -1, "ERROR level appears in formatted line");

    cleanTestDir();
})();

// --- 5.3: Test log rotation deletes files older than 14 days ---
console.log("\n--- 5.3: Rotation deletes old files ---");
(function () {
    cleanTestDir();
    var logger = freshLogger();

    // Create old log files (15 and 20 days ago)
    var old15 = createOldLogFile(15);
    var old20 = createOldLogFile(20);

    assert(listLogFiles().length === 2, "Two old log files exist before rotation");

    // Trigger rotation by logging (first write triggers rotation)
    logger.log("INFO", "test", "trigger rotation");

    var remaining = listLogFiles();
    assert(remaining.indexOf(old15) === -1, "15-day-old file deleted by rotation");
    assert(remaining.indexOf(old20) === -1, "20-day-old file deleted by rotation");

    cleanTestDir();
})();

// --- 5.4: Test rotation preserves files newer than 14 days ---
console.log("\n--- 5.4: Rotation preserves recent files ---");
(function () {
    cleanTestDir();
    var logger = freshLogger();

    // Create recent files (5 and 10 days ago)
    var recent5 = createOldLogFile(5);
    var recent10 = createOldLogFile(10);
    // Create old file (20 days ago)
    var old20 = createOldLogFile(20);

    assert(listLogFiles().length === 3, "Three log files exist before rotation");

    logger.log("INFO", "test", "trigger rotation");

    var remaining = listLogFiles();
    assert(remaining.indexOf(recent5) !== -1, "5-day-old file preserved");
    assert(remaining.indexOf(recent10) !== -1, "10-day-old file preserved");
    assert(remaining.indexOf(old20) === -1, "20-day-old file deleted");

    cleanTestDir();
})();

// --- 5.4b: Test exact 14-day boundary (preserved, not deleted) ---
console.log("\n--- 5.4b: Exact 14-day boundary ---");
(function () {
    cleanTestDir();
    var logger = freshLogger();

    // Exactly 14 days old — should be preserved ("older than 14 days" = strictly older)
    var exact14 = createOldLogFile(14);
    // 15 days old — should be deleted
    var old15 = createOldLogFile(15);

    logger.log("INFO", "test", "trigger rotation");

    var remaining = listLogFiles();
    assert(remaining.indexOf(exact14) !== -1, "Exactly 14-day-old file is preserved (not strictly older)");
    assert(remaining.indexOf(old15) === -1, "15-day-old file is deleted");

    cleanTestDir();
})();

// --- 5.5: Test silent failure when directory is unwritable ---
console.log("\n--- 5.5: Silent failure on unwritable directory ---");
(function () {
    cleanTestDir();
    var logger = freshLogger();

    // Point to an impossible directory path
    logger._setLogDir("/nonexistent/impossible/path/logs");
    logger._resetRotationDate();

    captureStart();
    var result = logger.log("ERROR", "test", "should not crash");
    captureStop();

    assert(result.success === false, "Returns { success: false } when directory unwritable");
    assert(typeof result.error === "string", "Returns error message as string");
    assert(result.error.length > 0, "Error message is not empty");

    // Should NOT throw
    var didNotThrow = true;
    try {
        logger.log("INFO", "test", "another call");
    } catch (e) {
        didNotThrow = false;
    }
    assert(didNotThrow, "log() does not throw even when file I/O fails");

    cleanTestDir();
})();

// --- 5.6: Test null/undefined parameters ---
console.log("\n--- 5.6: Null/undefined parameters ---");
(function () {
    cleanTestDir();
    var logger = freshLogger();

    // null level
    var r1 = logger.log(null, "test", "msg");
    assert(r1.success === true, "log(null, ...) returns success");
    assert(r1.data.line.indexOf("[INFO]") !== -1, "null level defaults to INFO");

    // undefined level
    var r2 = logger.log(undefined, "test", "msg");
    assert(r2.success === true, "log(undefined, ...) returns success");
    assert(r2.data.line.indexOf("[INFO]") !== -1, "undefined level defaults to INFO");

    // null moduleName
    var r3 = logger.log("INFO", null, "msg");
    assert(r3.success === true, "log(INFO, null, ...) returns success");
    assert(r3.data.line.indexOf("[unknown]") !== -1, "null moduleName defaults to 'unknown'");

    // undefined moduleName
    var r4 = logger.log("INFO", undefined, "msg");
    assert(r4.success === true, "log(INFO, undefined, ...) returns success");

    // null message
    var r5 = logger.log("INFO", "test", null);
    assert(r5.success === true, "log(INFO, test, null) returns success");

    // undefined message
    var r6 = logger.log("INFO", "test", undefined);
    assert(r6.success === true, "log(INFO, test, undefined) returns success");

    // all null
    var r7 = logger.log(null, null, null);
    assert(r7.success === true, "log(null, null, null) returns success");

    // all undefined
    var r8 = logger.log(undefined, undefined, undefined);
    assert(r8.success === true, "log(undefined, undefined, undefined) returns success");

    cleanTestDir();
})();

// --- 5.7: Test invalid log levels ---
console.log("\n--- 5.7: Invalid log levels default to INFO ---");
(function () {
    cleanTestDir();
    var logger = freshLogger();

    var r1 = logger.log("INVALID", "test", "msg");
    assert(r1.success === true, "Invalid level returns success");
    assert(r1.data.line.indexOf("[INFO]") !== -1, "Invalid level 'INVALID' defaults to INFO");

    var r2 = logger.log("DEBUG", "test", "msg");
    assert(r2.data.line.indexOf("[INFO]") !== -1, "Invalid level 'DEBUG' defaults to INFO");

    var r3 = logger.log("info", "test", "msg");
    assert(r3.data.line.indexOf("[INFO]") !== -1, "Lowercase 'info' defaults to INFO (case-sensitive)");

    var r4 = logger.log("", "test", "msg");
    assert(r4.data.line.indexOf("[INFO]") !== -1, "Empty string level defaults to INFO");

    var r5 = logger.log(42, "test", "msg");
    assert(r5.data.line.indexOf("[INFO]") !== -1, "Numeric level defaults to INFO");

    cleanTestDir();
})();

// --- 5.8: Test backward compatibility ---
console.log("\n--- 5.8: Backward compatibility ---");
(function () {
    cleanTestDir();
    var logger = freshLogger();

    // Same API signature as stub
    assert(typeof logger.log === "function", "log function is exported");

    // Returns { success, data } on success
    var result = logger.log("INFO", "test", "compat test");
    assert(result.success === true, "Returns { success: true }");
    assert(result.data !== undefined, "Returns data property");
    assert(result.data.line !== undefined, "Returns data.line property");
    assert(typeof result.data.line === "string", "data.line is a string");

    // Format is consistent
    assert(result.data.line.indexOf("[INFO]") !== -1, "Line contains [INFO]");
    assert(result.data.line.indexOf("[test]") !== -1, "Line contains [test]");
    assert(result.data.line.indexOf("compat test") !== -1, "Line contains message");

    cleanTestDir();
})();

// Now verify config.js and main.js still work with the new logger
console.log("\n--- 5.8b: Config and main still work with new logger ---");
(function () {
    cleanTestDir();

    // Fresh require to use the new log.js
    delete require.cache[require.resolve("./log.js")];
    delete require.cache[require.resolve("./config.js")];
    delete require.cache[require.resolve("./main.js")];

    // Re-point log dir so we don't pollute
    var logger = require("./log.js");
    logger._setLogDir(TEST_LOG_DIR);
    logger._resetRotationDate();

    var config = require("./config.js");
    var main = require("./main.js");

    // Config still loads (uses logger internally)
    var configResult = config.getConfig();
    assert(configResult.success === true, "config.getConfig() works with new logger");

    // Main dispatch still works (uses logger internally)
    // "book" calls booking.bookWeek() which fails in Node.js (no UI) — expected
    var bookResult = main.dispatch("book");
    assert(bookResult.success === false, "main.dispatch('book') fails gracefully in Node.js (no UI)");

    cleanTestDir();
})();

// --- 5.3b: Test very long messages ---
console.log("\n--- Edge: Very long messages ---");
(function () {
    cleanTestDir();
    var logger = freshLogger();

    var longMsg = "";
    for (var i = 0; i < 10000; i++) { longMsg += "x"; }

    var result = logger.log("INFO", "test", longMsg);
    assert(result.success === true, "Very long message (10K chars) logs without crashing");
    assert(result.data.line.indexOf(longMsg) !== -1, "Long message preserved in output");

    var files = listLogFiles();
    var content = readLogFile(files[0]);
    assert(content.indexOf(longMsg) !== -1, "Long message written to file completely");

    cleanTestDir();
})();

// --- Test rotation only runs once per day ---
console.log("\n--- Edge: Rotation runs once per day ---");
(function () {
    cleanTestDir();
    var logger = freshLogger();

    var old = createOldLogFile(20);
    logger.log("INFO", "test", "first call - triggers rotation");

    assert(listLogFiles().indexOf(old) === -1, "Old file deleted on first call");

    // Create another old file — rotation should NOT run again same day
    var old2 = createOldLogFile(18);
    logger.log("INFO", "test", "second call - no rotation");

    assert(listLogFiles().indexOf(old2) !== -1, "18-day-old file survives second call (rotation skipped)");

    cleanTestDir();
})();

// --- 5.9: Run existing tests to verify no regressions ---
console.log("\n--- 5.9: Regression check ---");
console.log("Running test-main.js and test-config.js regressions...");
console.log("(These are run separately. This test verifies log module exports are intact.)");
(function () {
    var logger = freshLogger();
    assert(typeof logger.log === "function", "log function exported");
    assert(typeof logger.rotateLogs === "function", "rotateLogs function exported");
})();

// Cleanup
cleanTestDir();

// Summary
console.log("\n--- Test Summary ---");
console.log("Passed: " + passed);
console.log("Failed: " + failed);
console.log("Total:  " + (passed + failed));

if (failed > 0) {
    process.exit(1);
}

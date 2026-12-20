/**
 * notifications.test.js — Tests for Story 3.1: Notification Channel and Base Module
 *
 * Run with Node.js: node autojs/tests/notifications.test.js
 * Tests notification payload builders, delivery bridge, and accessibility compliance.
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
var TEST_DIR = path.join(__dirname, "_test_notif_tmp");
var TEST_STATE_FILE = path.join(TEST_DIR, "state.json");

function setupTestDir() {
    if (!fs.existsSync(TEST_DIR)) {
        fs.mkdirSync(TEST_DIR, { recursive: true });
    }
}

function cleanupTestDir() {
    if (fs.existsSync(TEST_STATE_FILE)) { fs.unlinkSync(TEST_STATE_FILE); }
    var bak = TEST_STATE_FILE + ".bak";
    if (fs.existsSync(bak)) { fs.unlinkSync(bak); }
    var tmp = TEST_STATE_FILE + ".tmp";
    if (fs.existsSync(tmp)) { fs.unlinkSync(tmp); }
    if (fs.existsSync(TEST_DIR)) {
        var remaining = fs.readdirSync(TEST_DIR);
        for (var i = 0; i < remaining.length; i++) {
            fs.unlinkSync(path.join(TEST_DIR, remaining[i]));
        }
        fs.rmdirSync(TEST_DIR);
    }
}

// Load modules
var stateModule = require("../state.js");
var notifications = require("../notifications.js");

// Point state to test directory
stateModule._setStatePath(TEST_STATE_FILE);

// ================================================================
// Test 5.1: success() returns correct payload
// ================================================================
console.log("\n--- Test 5.1: success() payload ---");

(function () {
    var result = notifications.success("Booking Confirmed", "Sunday ride booked");
    assert(result.success === true, "success() returns success: true");
    assert(result.data.tint === "#4CAF50", "success() has green tint");
    assert(result.data.priority === 2, "success() has low priority (2)");
    assert(result.data.sound === false, "success() has sound false");
    assert(result.data.vibration === false, "success() has vibration false");
    assert(result.data.group === "uberbot", "success() has group tag 'uberbot'");
    assert(result.data.title === "Booking Confirmed", "success() preserves title");
    assert(result.data.body === "Sunday ride booked", "success() preserves body");
})();

// ================================================================
// Test 5.2: actionRequired() returns correct payload
// ================================================================
console.log("\n--- Test 5.2: actionRequired() payload ---");

(function () {
    var buttons = [
        { label: "Keep This Booking", action: "keep" },
        { label: "Cancel Tomorrow's Ride", action: "cancel" }
    ];
    var result = notifications.actionRequired("Evening Reminder", "Tomorrow's ride is booked", buttons);
    assert(result.success === true, "actionRequired() returns success: true");
    assert(result.data.tint === "#2196F3", "actionRequired() has blue tint");
    assert(result.data.priority === 3, "actionRequired() has default priority (3)");
    assert(result.data.sound === true, "actionRequired() has sound true");
    assert(result.data.buttons.length === 2, "actionRequired() has 2 buttons");
    assert(result.data.buttons[0].label === "Keep This Booking", "actionRequired() first button label correct");
    assert(result.data.buttons[1].label === "Cancel Tomorrow's Ride", "actionRequired() second button label correct");
    assert(result.data.group === "uberbot", "actionRequired() has group tag 'uberbot'");
})();

// ================================================================
// Test 5.3: error() returns correct payload
// ================================================================
console.log("\n--- Test 5.3: error() payload ---");

(function () {
    var result = notifications.error("Ignored Title", "Booking failed due to network timeout");
    assert(result.success === true, "error() returns success: true");
    assert(result.data.tint === "#F44336", "error() has red tint");
    assert(result.data.priority === 4, "error() has high priority (4)");
    assert(result.data.vibration === true, "error() has vibration true");
    assert(result.data.sound === true, "error() has sound true");
    assert(result.data.persistent === true, "error() has persistent true");
    assert(result.data.title === "UberBot - Action Needed", "error() overrides title to 'UberBot - Action Needed'");
    assert(result.data.group === "uberbot", "error() has group tag 'uberbot'");
})();

// ================================================================
// Test 5.4: cancellation() returns correct payload
// ================================================================
console.log("\n--- Test 5.4: cancellation() payload ---");

(function () {
    var result = notifications.cancellation("Ride Cancelled", "Monday's ride has been cancelled");
    assert(result.success === true, "cancellation() returns success: true");
    assert(result.data.priority === 2, "cancellation() has low priority (2)");
    assert(result.data.sound === false, "cancellation() is silent (sound false)");
    assert(result.data.vibration === false, "cancellation() is silent (vibration false)");
    assert(result.data.autoClear === 3600000, "cancellation() has autoClear 3600000 (1hr)");
    assert(result.data.group === "uberbot", "cancellation() has group tag 'uberbot'");
})();

// ================================================================
// Test 5.5: All payloads include group: "uberbot"
// ================================================================
console.log("\n--- Test 5.5: All payloads include group tag ---");

(function () {
    var successResult = notifications.success("Test", "body");
    var actionResult = notifications.actionRequired("Test", "body", []);
    var errorResult = notifications.error("Test", "body");
    var cancelResult = notifications.cancellation("Test", "body");

    assert(successResult.data.group === "uberbot", "success() group is 'uberbot'");
    assert(actionResult.data.group === "uberbot", "actionRequired() group is 'uberbot'");
    assert(errorResult.data.group === "uberbot", "error() group is 'uberbot'");
    assert(cancelResult.data.group === "uberbot", "cancellation() group is 'uberbot'");
})();

// ================================================================
// Test 5.6: send() writes to state.json pendingNotification field
// ================================================================
console.log("\n--- Test 5.6: send() writes pendingNotification ---");

(function () {
    setupTestDir();
    // Write a clean initial state
    fs.writeFileSync(TEST_STATE_FILE, JSON.stringify({}, null, 2), "utf8");

    var payload = notifications.success("Test Send", "Testing delivery bridge");
    var sendResult = notifications.send(payload.data);
    assert(sendResult.success === true, "send() returns success: true");

    // Read state.json and check pendingNotification
    var stateContent = JSON.parse(fs.readFileSync(TEST_STATE_FILE, "utf8"));
    assert(stateContent.pendingNotification !== null && stateContent.pendingNotification !== undefined,
        "send() writes pendingNotification to state.json");
    assert(stateContent.pendingNotification.title === "Test Send",
        "send() pendingNotification has correct title");
    assert(stateContent.pendingNotification.group === "uberbot",
        "send() pendingNotification has group tag");

    cleanupTestDir();
})();

// ================================================================
// Test 5.7: clearPending() sets pendingNotification to null
// ================================================================
console.log("\n--- Test 5.7: clearPending() clears pendingNotification ---");

(function () {
    setupTestDir();
    // Write state with a pending notification
    fs.writeFileSync(TEST_STATE_FILE, JSON.stringify({
        pendingNotification: { title: "Old", body: "Should be cleared" }
    }, null, 2), "utf8");

    var clearResult = notifications.clearPending();
    assert(clearResult.success === true, "clearPending() returns success: true");

    var stateContent = JSON.parse(fs.readFileSync(TEST_STATE_FILE, "utf8"));
    assert(stateContent.pendingNotification === null,
        "clearPending() sets pendingNotification to null");

    cleanupTestDir();
})();

// ================================================================
// Additional tests: Accessibility compliance
// ================================================================
console.log("\n--- Additional: Accessibility compliance ---");

(function () {
    // Test HTML stripping
    var result = notifications.success("<b>Bold Title</b>", "Body with <a href='x'>link</a>");
    assert(result.data.title === "Bold Title", "HTML tags stripped from title");
    assert(result.data.body === "Body with link", "HTML tags stripped from body");

    // Test markdown stripping
    var mdResult = notifications.success("**Bold** Title", "Body with `code` and [link](http://example.com)");
    assert(mdResult.data.title === "Bold Title", "Markdown bold stripped from title");
    assert(mdResult.data.body === "Body with code and link", "Markdown code and links stripped from body");

    // Test accessibilityText is populated
    var accResult = notifications.actionRequired("Reminder", "Check your ride", [
        { label: "Keep This Booking", action: "keep" }
    ]);
    assert(accResult.data.accessibilityText === "Reminder. Check your ride. Keep This Booking",
        "accessibilityText concatenates title + body + button labels");

    // Test generic button label warning (doesn't fail, just logs warning)
    var genericResult = notifications.actionRequired("Test", "body", [
        { label: "Cancel", action: "cancel_action" }
    ]);
    assert(genericResult.success === true, "Generic button label still builds successfully (but logs warning)");
})();

// ================================================================
// Additional tests: buildNotification edge cases
// ================================================================
console.log("\n--- Additional: buildNotification edge cases ---");

(function () {
    var result = notifications.buildNotification(null);
    assert(result.success === false, "buildNotification(null) returns error");

    var emptyResult = notifications.buildNotification({});
    assert(emptyResult.success === true, "buildNotification({}) works with defaults");
    assert(emptyResult.data.title === "UberBot", "Default title is 'UberBot'");
    assert(emptyResult.data.group === "uberbot", "Default group is 'uberbot'");
})();

// ================================================================
// Review fix: send() clears stale fields before writing new payload
// ================================================================
console.log("\n--- Review fix: send() prevents stale field leak ---");

(function () {
    setupTestDir();
    fs.writeFileSync(TEST_STATE_FILE, JSON.stringify({}, null, 2), "utf8");

    // Send an error notification (has persistent: true)
    var errPayload = notifications.error("err", "error body");
    notifications.send(errPayload.data);

    // Send a success notification (no persistent field)
    var successPayload = notifications.success("ok", "success body");
    notifications.send(successPayload.data);

    var stateContent = JSON.parse(fs.readFileSync(TEST_STATE_FILE, "utf8"));
    assert(stateContent.pendingNotification.persistent === false,
        "send() does not leak persistent:true from previous error notification");
    assert(stateContent.pendingNotification.title === "ok",
        "send() replaces previous notification title completely");
    assert(stateContent.pendingNotification.priority === 2,
        "send() replaces previous notification priority (was 4, now 2)");

    cleanupTestDir();
})();

// ================================================================
// Review fix: send() unwraps result wrappers
// ================================================================
console.log("\n--- Review fix: send() unwraps {success, data} wrappers ---");

(function () {
    setupTestDir();
    fs.writeFileSync(TEST_STATE_FILE, JSON.stringify({}, null, 2), "utf8");

    // Pass the full result wrapper instead of .data
    var wrapper = notifications.success("Wrapped", "wrapper test");
    var sendResult = notifications.send(wrapper);  // passing wrapper, not wrapper.data
    assert(sendResult.success === true, "send() accepts result wrapper without error");

    var stateContent = JSON.parse(fs.readFileSync(TEST_STATE_FILE, "utf8"));
    assert(stateContent.pendingNotification.title === "Wrapped",
        "send() unwraps wrapper and writes .data payload");
    assert(stateContent.pendingNotification.group === "uberbot",
        "send() unwrapped payload has correct group tag");
    assert(stateContent.pendingNotification.success === undefined,
        "send() unwrapped payload does not contain wrapper's success field");

    cleanupTestDir();
})();

// ================================================================
// Review fix: send() rejects invalid arguments
// ================================================================
console.log("\n--- Review fix: send() rejects invalid arguments ---");

(function () {
    var nullResult = notifications.send(null);
    assert(nullResult.success === false, "send(null) returns error");

    var stringResult = notifications.send("not a payload");
    assert(stringResult.success === false, "send(string) returns error");
})();

// ================================================================
// Test 5.8: Run existing tests to verify no regressions
// ================================================================
console.log("\n--- Test 5.8: Regression check ---");
console.log("(Regression tests run separately via existing test-*.js files)");

// ================================================================
// Story 3-2: Booking Confirmation Notification Tests
// ================================================================

// ================================================================
// Test 3.2-1: buildBookingConfirmation() with all-success state
// ================================================================
console.log("\n--- Test 3.2-1: buildBookingConfirmation() all-success ---");

(function () {
    // Uses actual state format from bookWeek(): currentWeek[day].go/.return
    var bookingState = {
        lastBookingResult: "success",
        currentWeek: {
            Sun: { go: { time: "08:00", status: "booked", actualTime: "08:00" }, "return": { time: "17:00", status: "booked", actualTime: "17:00" } },
            Mon: { go: { time: "08:00", status: "booked", actualTime: "08:00" }, "return": { time: "17:00", status: "booked", actualTime: "17:00" } },
            Tue: { go: { time: "08:00", status: "booked", actualTime: "08:00" }, "return": { time: "17:00", status: "booked", actualTime: "17:00" } },
            Wed: { go: { time: "08:00", status: "booked", actualTime: "08:00" }, "return": { time: "17:00", status: "booked", actualTime: "17:00" } },
            Thu: { go: { time: "08:00", status: "booked", actualTime: "08:00" }, "return": { time: "17:00", status: "booked", actualTime: "17:00" } }
        }
    };

    var result = notifications.buildBookingConfirmation(bookingState);
    assert(result.success === true, "buildBookingConfirmation(success) returns success: true");
    assert(result.data.tint === "#4CAF50", "buildBookingConfirmation(success) has green tint");
    assert(result.data.priority === 2, "buildBookingConfirmation(success) has low priority");
    assert(result.data.sound === false, "buildBookingConfirmation(success) is silent");
    assert(result.data.vibration === false, "buildBookingConfirmation(success) no vibration");
    assert(result.data.autoClear === 14400000, "buildBookingConfirmation(success) autoClear is 4hr (14400000)");
    assert(result.data.body === "Booked your week -- Sun-Thu, 8:00am go, 5:00pm return.",
        "buildBookingConfirmation(success) has correct message format");
})();

// ================================================================
// Test 3.2-2: buildBookingConfirmation() with partial state
// ================================================================
console.log("\n--- Test 3.2-2: buildBookingConfirmation() partial ---");

(function () {
    var bookingState = {
        lastBookingResult: "partial",
        currentWeek: {
            Sun: { go: { time: "08:00", status: "booked", actualTime: "08:00" }, "return": { time: "17:00", status: "booked", actualTime: "17:00" } },
            Mon: { go: { time: "07:30", status: "fallback", actualTime: "07:30", preferredTime: "08:00" }, "return": { time: "17:00", status: "booked", actualTime: "17:00" } },
            Tue: { go: { time: "08:00", status: "booked", actualTime: "08:00" }, "return": { time: "17:00", status: "booked", actualTime: "17:00" } },
            Wed: { go: { time: "08:30", status: "fallback", actualTime: "08:30", preferredTime: "08:00" }, "return": { time: "17:00", status: "booked", actualTime: "17:00" } },
            Thu: { go: { time: "08:00", status: "booked", actualTime: "08:00" }, "return": { time: "17:00", status: "booked", actualTime: "17:00" } }
        }
    };

    var result = notifications.buildBookingConfirmation(bookingState);
    assert(result.success === true, "buildBookingConfirmation(partial) returns success: true");
    assert(result.data.tint === "#FFC107", "buildBookingConfirmation(partial) has amber tint");
    assert(result.data.priority === 2, "buildBookingConfirmation(partial) has low priority");
    assert(result.data.sound === false, "buildBookingConfirmation(partial) is silent");
    assert(result.data.autoClear === 14400000, "buildBookingConfirmation(partial) autoClear is 4hr (14400000)");

    // Check body lists fallback days with full day names
    var body = result.data.body;
    assert(body.indexOf("Monday") !== -1, "buildBookingConfirmation(partial) body mentions Monday (full name)");
    assert(body.indexOf("Wednesday") !== -1, "buildBookingConfirmation(partial) body mentions Wednesday (full name)");
    assert(body.indexOf("8:00am full -- booked 7:30am instead.") !== -1,
        "buildBookingConfirmation(partial) body shows Monday fallback details");
    assert(body.indexOf("8:00am full -- booked 8:30am instead.") !== -1,
        "buildBookingConfirmation(partial) body shows Wednesday fallback details");
    assert(body.indexOf("All other days at 8:00am.") !== -1,
        "buildBookingConfirmation(partial) body shows non-fallback days summary");
})();

// ================================================================
// Test 3.2-3: formatBookingSummary() correctly formats day/time pairs
// ================================================================
console.log("\n--- Test 3.2-3: formatBookingSummary() ---");

(function () {
    // All preferred times — dynamic message from actual data
    var allPreferred = {
        Sun: { go: { time: "08:00", status: "booked", actualTime: "08:00" }, "return": { time: "17:00", status: "booked", actualTime: "17:00" } },
        Mon: { go: { time: "08:00", status: "booked", actualTime: "08:00" }, "return": { time: "17:00", status: "booked", actualTime: "17:00" } },
        Tue: { go: { time: "08:00", status: "booked", actualTime: "08:00" }, "return": { time: "17:00", status: "booked", actualTime: "17:00" } },
        Wed: { go: { time: "08:00", status: "booked", actualTime: "08:00" }, "return": { time: "17:00", status: "booked", actualTime: "17:00" } },
        Thu: { go: { time: "08:00", status: "booked", actualTime: "08:00" }, "return": { time: "17:00", status: "booked", actualTime: "17:00" } }
    };
    var allResult = notifications.formatBookingSummary(allPreferred);
    assert(allResult === "Booked your week -- Sun-Thu, 8:00am go, 5:00pm return.",
        "formatBookingSummary() all preferred returns dynamic message");

    // All preferred with non-default times
    var altTimes = {
        Sun: { go: { time: "07:00", status: "booked", actualTime: "07:00" }, "return": { time: "16:00", status: "booked", actualTime: "16:00" } },
        Mon: { go: { time: "07:00", status: "booked", actualTime: "07:00" }, "return": { time: "16:00", status: "booked", actualTime: "16:00" } },
        Tue: { go: { time: "07:00", status: "booked", actualTime: "07:00" }, "return": { time: "16:00", status: "booked", actualTime: "16:00" } }
    };
    var altResult = notifications.formatBookingSummary(altTimes);
    assert(altResult === "Booked your week -- Sun-Tue, 7:00am go, 4:00pm return.",
        "formatBookingSummary() non-default times builds dynamic message");

    // Single go fallback
    var singleFallback = {
        Sun: { go: { time: "07:30", status: "fallback", actualTime: "07:30", preferredTime: "08:00" } },
        Mon: { go: { time: "08:00", status: "booked", actualTime: "08:00" } },
        Tue: { go: { time: "08:00", status: "booked", actualTime: "08:00" } },
        Wed: { go: { time: "08:00", status: "booked", actualTime: "08:00" } },
        Thu: { go: { time: "08:00", status: "booked", actualTime: "08:00" } }
    };
    var singleResult = notifications.formatBookingSummary(singleFallback);
    assert(singleResult.indexOf("Sunday") !== -1, "formatBookingSummary() single fallback uses full day name");
    assert(singleResult.indexOf("7:30am") !== -1, "formatBookingSummary() single fallback shows actual time");

    // Return trip fallback
    var returnFallback = {
        Sun: { go: { time: "08:00", status: "booked", actualTime: "08:00" }, "return": { time: "17:30", status: "fallback", actualTime: "17:30", preferredTime: "17:00" } },
        Mon: { go: { time: "08:00", status: "booked", actualTime: "08:00" }, "return": { time: "17:00", status: "booked", actualTime: "17:00" } }
    };
    var retResult = notifications.formatBookingSummary(returnFallback);
    assert(retResult.indexOf("Sunday return") !== -1, "formatBookingSummary() return fallback mentions 'Sunday return'");
    assert(retResult.indexOf("5:00pm full -- booked 5:30pm instead") !== -1,
        "formatBookingSummary() return fallback shows preferred and actual times");

    // Edge case: null/undefined
    var nullResult = notifications.formatBookingSummary(null);
    assert(nullResult === "", "formatBookingSummary(null) returns empty string");

    // Edge case: empty object returns empty string (no days = nothing booked)
    var emptyResult = notifications.formatBookingSummary({});
    assert(emptyResult === "", "formatBookingSummary({}) returns empty string");
})();

// ================================================================
// Test 3.2-4: autoClear is 14400000 (4 hours) for both success and partial
// ================================================================
console.log("\n--- Test 3.2-4: autoClear 4hr for both success and partial ---");

(function () {
    var successState = {
        lastBookingResult: "success",
        currentWeek: {
            Sun: { go: { time: "08:00", status: "booked", actualTime: "08:00" } },
            Mon: { go: { time: "08:00", status: "booked", actualTime: "08:00" } },
            Tue: { go: { time: "08:00", status: "booked", actualTime: "08:00" } },
            Wed: { go: { time: "08:00", status: "booked", actualTime: "08:00" } },
            Thu: { go: { time: "08:00", status: "booked", actualTime: "08:00" } }
        }
    };
    var partialState = {
        lastBookingResult: "partial",
        currentWeek: {
            Sun: { go: { time: "07:30", status: "fallback", actualTime: "07:30", preferredTime: "08:00" } },
            Mon: { go: { time: "08:00", status: "booked", actualTime: "08:00" } },
            Tue: { go: { time: "08:00", status: "booked", actualTime: "08:00" } },
            Wed: { go: { time: "08:00", status: "booked", actualTime: "08:00" } },
            Thu: { go: { time: "08:00", status: "booked", actualTime: "08:00" } }
        }
    };

    var successResult = notifications.buildBookingConfirmation(successState);
    var partialResult = notifications.buildBookingConfirmation(partialState);

    assert(successResult.data.autoClear === 14400000, "success autoClear is 14400000 (4hr)");
    assert(partialResult.data.autoClear === 14400000, "partial autoClear is 14400000 (4hr)");
})();

// ================================================================
// Test 3.2-5: buildBookingConfirmation() edge cases
// ================================================================
console.log("\n--- Test 3.2-5: buildBookingConfirmation() edge cases ---");

(function () {
    var nullResult = notifications.buildBookingConfirmation(null);
    assert(nullResult.success === false, "buildBookingConfirmation(null) returns error");

    var failedResult = notifications.buildBookingConfirmation({ lastBookingResult: "failed", currentWeek: {} });
    assert(failedResult.success === false, "buildBookingConfirmation(failed) returns error for unexpected result");
})();

// ================================================================
// Test 3.2-6: formatTime12h input guard (review fix)
// ================================================================
console.log("\n--- Test 3.2-6: formatTime12h input guard ---");

(function () {
    // formatTime12h is internal, test via formatBookingSummary with bad data
    var badData = {
        Sun: { go: { time: null, status: "fallback", actualTime: null, preferredTime: undefined } }
    };
    // Should not crash — gracefully handle bad input
    var result = notifications.formatBookingSummary(badData);
    assert(typeof result === "string", "formatBookingSummary with bad time data does not crash");
})();

// ================================================================
// Test 3.2-7: Return trip fallback appears in notification (review fix)
// ================================================================
console.log("\n--- Test 3.2-7: Return trip fallback in notification ---");

(function () {
    var bookingState = {
        lastBookingResult: "partial",
        currentWeek: {
            Sun: { go: { time: "08:00", status: "booked", actualTime: "08:00" }, "return": { time: "17:30", status: "fallback", actualTime: "17:30", preferredTime: "17:00" } },
            Mon: { go: { time: "08:00", status: "booked", actualTime: "08:00" }, "return": { time: "17:00", status: "booked", actualTime: "17:00" } },
            Tue: { go: { time: "08:00", status: "booked", actualTime: "08:00" }, "return": { time: "17:00", status: "booked", actualTime: "17:00" } },
            Wed: { go: { time: "08:00", status: "booked", actualTime: "08:00" }, "return": { time: "17:00", status: "booked", actualTime: "17:00" } },
            Thu: { go: { time: "08:00", status: "booked", actualTime: "08:00" }, "return": { time: "17:00", status: "booked", actualTime: "17:00" } }
        }
    };
    var result = notifications.buildBookingConfirmation(bookingState);
    assert(result.success === true, "Return fallback notification builds successfully");
    assert(result.data.tint === "#FFC107", "Return fallback gets amber tint");
    assert(result.data.body.indexOf("Sunday return") !== -1, "Return fallback body mentions 'Sunday return'");
    assert(result.data.body.indexOf("5:00pm full -- booked 5:30pm instead") !== -1,
        "Return fallback body shows time details");
})();

// ================================================================
// Story 3-3: Evening Keep/Cancel Reminder Tests
// ================================================================

// ================================================================
// Test 3.3-1: buildEveningReminder() returns correct payload
// ================================================================
console.log("\n--- Test 3.3-1: buildEveningReminder() payload ---");

(function () {
    var booking = { day: "Mon", goTime: "08:00", returnTime: "17:00", status: "booked" };
    var result = notifications.buildEveningReminder(booking);
    assert(result.success === true, "buildEveningReminder() returns success: true");
    assert(result.data.tint === "#2196F3", "buildEveningReminder() has blue tint");
    assert(result.data.priority === 3, "buildEveningReminder() has default priority (3)");
    assert(result.data.sound === true, "buildEveningReminder() has sound true");
    assert(result.data.vibration === false, "buildEveningReminder() has vibration false");
    assert(result.data.buttons.length === 2, "buildEveningReminder() has 2 buttons");
    assert(result.data.buttons[0].label === "Keep This Booking", "First button is 'Keep This Booking'");
    assert(result.data.buttons[0].action === "uberbot_keep", "First button action is 'uberbot_keep'");
    assert(result.data.buttons[1].label === "Cancel Tomorrow's Ride", "Second button is 'Cancel Tomorrow\\'s Ride'");
    assert(result.data.buttons[1].action === "uberbot_cancel_tomorrow", "Second button action is 'uberbot_cancel_tomorrow'");
})();

// ================================================================
// Test 3.3-2: buildEveningReminder() message includes tomorrow's time
// ================================================================
console.log("\n--- Test 3.3-2: buildEveningReminder() message includes time ---");

(function () {
    var booking = { day: "Tue", goTime: "08:00", returnTime: "17:00", status: "booked" };
    var result = notifications.buildEveningReminder(booking);
    assert(result.data.body.indexOf("8:00am") !== -1, "Body includes tomorrow's booked time in 12h format (8:00am)");
    assert(result.data.body.indexOf("Keep?") !== -1, "Body includes 'Keep?' prompt");

    // Non-default time
    var altBooking = { day: "Wed", goTime: "07:30", returnTime: "16:00", status: "booked" };
    var altResult = notifications.buildEveningReminder(altBooking);
    assert(altResult.data.body.indexOf("7:30am") !== -1, "Body includes non-default time (7:30am)");
})();

// ================================================================
// Test 3.3-3: getTomorrowWorkday() returns correct day for each day
// ================================================================
console.log("\n--- Test 3.3-3: getTomorrowWorkday() workday results ---");

(function () {
    // Saturday evening -> tomorrow is Sunday (workday)
    var sat = new Date(2026, 2, 28, 21, 0); // Sat Mar 28 2026 9pm
    assert(notifications.getTomorrowWorkday(sat) === "Sun", "Saturday evening -> tomorrow is Sun (workday)");

    // Sunday evening -> tomorrow is Monday (workday)
    var sun = new Date(2026, 2, 29, 21, 0); // Sun Mar 29 2026 9pm
    assert(notifications.getTomorrowWorkday(sun) === "Mon", "Sunday evening -> tomorrow is Mon (workday)");

    // Monday evening -> tomorrow is Tuesday (workday)
    var mon = new Date(2026, 2, 30, 21, 0); // Mon Mar 30 2026 9pm
    assert(notifications.getTomorrowWorkday(mon) === "Tue", "Monday evening -> tomorrow is Tue (workday)");

    // Tuesday evening -> tomorrow is Wednesday (workday)
    var tue = new Date(2026, 2, 31, 21, 0); // Tue Mar 31 2026 9pm
    assert(notifications.getTomorrowWorkday(tue) === "Wed", "Tuesday evening -> tomorrow is Wed (workday)");

    // Wednesday evening -> tomorrow is Thursday (workday)
    var wed = new Date(2026, 3, 1, 21, 0); // Wed Apr 1 2026 9pm
    assert(notifications.getTomorrowWorkday(wed) === "Thu", "Wednesday evening -> tomorrow is Thu (workday)");
})();

// ================================================================
// Test 3.3-4: getTomorrowWorkday() returns null for non-workday transitions
// ================================================================
console.log("\n--- Test 3.3-4: getTomorrowWorkday() non-workday results ---");

(function () {
    // Thursday evening -> tomorrow is Friday (NOT a workday)
    var thu = new Date(2026, 3, 2, 21, 0); // Thu Apr 2 2026 9pm
    assert(notifications.getTomorrowWorkday(thu) === null, "Thursday evening -> tomorrow is Fri (null, not a workday)");

    // Friday evening -> tomorrow is Saturday (NOT a workday)
    var fri = new Date(2026, 3, 3, 21, 0); // Fri Apr 3 2026 9pm
    assert(notifications.getTomorrowWorkday(fri) === null, "Friday evening -> tomorrow is Sat (null, not a workday)");
})();

// ================================================================
// Test 3.3-5: buildEveningReminder() edge cases
// ================================================================
console.log("\n--- Test 3.3-5: buildEveningReminder() edge cases ---");

(function () {
    var nullResult = notifications.buildEveningReminder(null);
    assert(nullResult.success === false, "buildEveningReminder(null) returns error");

    var stringResult = notifications.buildEveningReminder("not an object");
    assert(stringResult.success === false, "buildEveningReminder(string) returns error");

    // autoDismiss should be a positive number (morning - evening, wrapping over midnight)
    var booking = { day: "Mon", goTime: "08:00", returnTime: "17:00", status: "booked" };
    var result = notifications.buildEveningReminder(booking);
    assert(typeof result.data.autoClear === "number" && result.data.autoClear > 0,
        "buildEveningReminder() autoClear is a positive number");
    // Default: 21:00 to 06:00 = 9 hours = 32400000ms
    assert(result.data.autoClear === 32400000,
        "buildEveningReminder() default autoClear is 9 hours (32400000ms)");
})();

// ================================================================
// Story 3-4: Saturday Weekly Check-In Tests
// ================================================================

// ================================================================
// Test 3.4-1: buildSaturdayCheckin() returns correct payload
// ================================================================
console.log("\n--- Test 3.4-1: buildSaturdayCheckin() payload ---");

(function () {
    var weekBookings = {
        Sun: { go: { time: "08:00", status: "booked", actualTime: "08:00" }, "return": { time: "17:00", status: "booked", actualTime: "17:00" } },
        Mon: { go: { time: "08:00", status: "booked", actualTime: "08:00" }, "return": { time: "17:00", status: "booked", actualTime: "17:00" } },
        Tue: { go: { time: "08:00", status: "booked", actualTime: "08:00" }, "return": { time: "17:00", status: "booked", actualTime: "17:00" } },
        Wed: { go: { time: "08:00", status: "booked", actualTime: "08:00" }, "return": { time: "17:00", status: "booked", actualTime: "17:00" } },
        Thu: { go: { time: "08:00", status: "booked", actualTime: "08:00" }, "return": { time: "17:00", status: "booked", actualTime: "17:00" } }
    };

    var result = notifications.buildSaturdayCheckin(weekBookings);
    assert(result.success === true, "buildSaturdayCheckin() returns success: true");
    assert(result.data.tint === "#2196F3", "buildSaturdayCheckin() has blue tint");
    assert(result.data.priority === 3, "buildSaturdayCheckin() has default priority (3)");
    assert(result.data.sound === true, "buildSaturdayCheckin() has sound true");
    assert(result.data.vibration === false, "buildSaturdayCheckin() has vibration false");
    assert(result.data.buttons.length === 2, "buildSaturdayCheckin() has 2 buttons");
    assert(result.data.buttons[0].label === "Keep All Bookings", "First button is 'Keep All Bookings'");
    assert(result.data.buttons[0].action === "uberbot_keep_all", "First button action is 'uberbot_keep_all'");
    assert(result.data.buttons[1].label === "Cancel All Next Week", "Second button is 'Cancel All Next Week'");
    assert(result.data.buttons[1].action === "uberbot_cancel_all", "Second button action is 'uberbot_cancel_all'");
})();

// ================================================================
// Test 3.4-2: buildSaturdayCheckin() message includes day range and times
// ================================================================
console.log("\n--- Test 3.4-2: buildSaturdayCheckin() message content ---");

(function () {
    var weekBookings = {
        Sun: { go: { time: "08:00", status: "booked", actualTime: "08:00" }, "return": { time: "17:00", status: "booked", actualTime: "17:00" } },
        Mon: { go: { time: "08:00", status: "booked", actualTime: "08:00" }, "return": { time: "17:00", status: "booked", actualTime: "17:00" } },
        Tue: { go: { time: "08:00", status: "booked", actualTime: "08:00" }, "return": { time: "17:00", status: "booked", actualTime: "17:00" } },
        Wed: { go: { time: "08:00", status: "booked", actualTime: "08:00" }, "return": { time: "17:00", status: "booked", actualTime: "17:00" } },
        Thu: { go: { time: "08:00", status: "booked", actualTime: "08:00" }, "return": { time: "17:00", status: "booked", actualTime: "17:00" } }
    };

    var result = notifications.buildSaturdayCheckin(weekBookings);
    assert(result.data.body.indexOf("Sun-Thu") !== -1, "Message includes day range 'Sun-Thu'");
    assert(result.data.body.indexOf("8:00am") !== -1, "Message includes go time '8:00am'");
    assert(result.data.body.indexOf("5:00pm") !== -1, "Message includes return time '5:00pm'");
    assert(result.data.body.indexOf("Keep next week's shuttles?") !== -1, "Message includes check-in question");

    // Different times per day
    var mixedBookings = {
        Sun: { go: { time: "07:00", status: "booked", actualTime: "07:00" }, "return": { time: "16:00", status: "booked", actualTime: "16:00" } },
        Mon: { go: { time: "08:00", status: "booked", actualTime: "08:00" }, "return": { time: "17:00", status: "booked", actualTime: "17:00" } }
    };

    var mixedResult = notifications.buildSaturdayCheckin(mixedBookings);
    assert(mixedResult.success === true, "buildSaturdayCheckin() with mixed times succeeds");
    assert(mixedResult.data.body.indexOf("Sun") !== -1, "Mixed times message mentions Sun");
    assert(mixedResult.data.body.indexOf("Mon") !== -1, "Mixed times message mentions Mon");
})();

// ================================================================
// Test 3.4-3: cancelAllWeekDays() updates all 5 workdays to cancelled
// ================================================================
console.log("\n--- Test 3.4-3: cancelAllWeekDays() cancels all workdays ---");

(function () {
    setupTestDir();
    var initialState = {
        currentWeek: {
            Sun: { go: { time: "08:00", status: "booked", actualTime: "08:00" }, "return": { time: "17:00", status: "booked", actualTime: "17:00" }, status: "booked" },
            Mon: { go: { time: "08:00", status: "booked", actualTime: "08:00" }, "return": { time: "17:00", status: "booked", actualTime: "17:00" }, status: "booked" },
            Tue: { go: { time: "08:00", status: "booked", actualTime: "08:00" }, "return": { time: "17:00", status: "booked", actualTime: "17:00" }, status: "booked" },
            Wed: { go: { time: "08:00", status: "booked", actualTime: "08:00" }, "return": { time: "17:00", status: "booked", actualTime: "17:00" }, status: "booked" },
            Thu: { go: { time: "08:00", status: "booked", actualTime: "08:00" }, "return": { time: "17:00", status: "booked", actualTime: "17:00" }, status: "booked" }
        }
    };
    fs.writeFileSync(TEST_STATE_FILE, JSON.stringify(initialState, null, 2), "utf8");

    var result = notifications.cancelAllWeekDays();
    assert(result.success === true, "cancelAllWeekDays() returns success: true");
    assert(result.data.cancelledDays.length === 5, "cancelAllWeekDays() cancels 5 days");
    assert(deepEqual(result.data.cancelledDays, ["Sun", "Mon", "Tue", "Wed", "Thu"]),
        "cancelAllWeekDays() returns all 5 workday abbreviations");

    cleanupTestDir();
})();

// ================================================================
// Test 3.4-4: After Cancel All, each day has status "cancelled" in state
// ================================================================
console.log("\n--- Test 3.4-4: State verification after Cancel All ---");

(function () {
    setupTestDir();
    var initialState = {
        currentWeek: {
            Sun: { go: { time: "08:00", status: "booked", actualTime: "08:00" }, status: "booked" },
            Mon: { go: { time: "08:00", status: "booked", actualTime: "08:00" }, status: "booked" },
            Tue: { go: { time: "08:00", status: "booked", actualTime: "08:00" }, status: "booked" },
            Wed: { go: { time: "08:00", status: "booked", actualTime: "08:00" }, status: "booked" },
            Thu: { go: { time: "08:00", status: "booked", actualTime: "08:00" }, status: "booked" }
        }
    };
    fs.writeFileSync(TEST_STATE_FILE, JSON.stringify(initialState, null, 2), "utf8");

    notifications.cancelAllWeekDays();

    var updatedState = JSON.parse(fs.readFileSync(TEST_STATE_FILE, "utf8"));
    var days = ["Sun", "Mon", "Tue", "Wed", "Thu"];
    for (var i = 0; i < days.length; i++) {
        assert(updatedState.currentWeek[days[i]].status === "cancelled",
            days[i] + " has status 'cancelled' after Cancel All");
    }

    cleanupTestDir();
})();

// ================================================================
// Test 3.4-5: Evening reminder skips days with status "cancelled"
// ================================================================
console.log("\n--- Test 3.4-5: Evening reminder skips cancelled days ---");

(function () {
    setupTestDir();

    var cancelledState = {
        currentWeek: {
            Mon: { go: { time: "08:00", status: "booked", actualTime: "08:00" }, status: "cancelled" }
        }
    };
    fs.writeFileSync(TEST_STATE_FILE, JSON.stringify(cancelledState, null, 2), "utf8");

    var mainModule = require("../main.js");

    var origGetTomorrow = notifications.getTomorrowWorkday;
    notifications.getTomorrowWorkday = function () { return "Mon"; };

    var result = mainModule.dispatch("evening_reminder");
    assert(result.success === true, "dispatch('evening_reminder') returns success for cancelled day");
    assert(result.data.sent === false, "Evening reminder NOT sent for cancelled day (sent: false)");

    notifications.getTomorrowWorkday = origGetTomorrow;

    cleanupTestDir();
})();

// ================================================================
// Test 3.4-6: buildSaturdayCheckin() edge cases
// ================================================================
console.log("\n--- Test 3.4-6: buildSaturdayCheckin() edge cases ---");

(function () {
    var nullResult = notifications.buildSaturdayCheckin(null);
    assert(nullResult.success === false, "buildSaturdayCheckin(null) returns error");

    var stringResult = notifications.buildSaturdayCheckin("not an object");
    assert(stringResult.success === false, "buildSaturdayCheckin(string) returns error");

    var allCancelled = {
        Sun: { go: { time: "08:00", status: "booked", actualTime: "08:00" }, status: "cancelled" },
        Mon: { go: { time: "08:00", status: "booked", actualTime: "08:00" }, status: "cancelled" }
    };
    var cancelledResult = notifications.buildSaturdayCheckin(allCancelled);
    assert(cancelledResult.success === false, "buildSaturdayCheckin() with all cancelled days returns error");

    var weekBookings = {
        Sun: { go: { time: "08:00", status: "booked", actualTime: "08:00" } }
    };
    var result = notifications.buildSaturdayCheckin(weekBookings);
    assert(typeof result.data.autoClear === "number" && result.data.autoClear > 0,
        "buildSaturdayCheckin() autoClear is a positive number");
    assert(result.data.autoClear === 50340000,
        "buildSaturdayCheckin() default autoClear is 13h59m (50340000ms)");
})();

// ================================================================
// Test 3.4-7: cancelAllWeekDays() with empty state
// ================================================================
console.log("\n--- Test 3.4-7: cancelAllWeekDays() edge cases ---");

(function () {
    setupTestDir();
    fs.writeFileSync(TEST_STATE_FILE, JSON.stringify({}, null, 2), "utf8");

    var result = notifications.cancelAllWeekDays();
    assert(result.success === true, "cancelAllWeekDays() with empty state returns success");
    assert(result.data.cancelledDays.length === 0, "cancelAllWeekDays() with empty state cancels 0 days");

    cleanupTestDir();
})();

// ================================================================
// Story 3-5: Cancellation Confirmation Notification Tests
// ================================================================

// ================================================================
// Test 3.5-1: buildSingleCancelConfirmation("Sunday") payload
// ================================================================
console.log("\n--- Test 3.5-1: buildSingleCancelConfirmation('Sunday') payload ---");

(function () {
    var result = notifications.buildSingleCancelConfirmation("Sunday");
    assert(result.success === true, "buildSingleCancelConfirmation('Sunday') returns success: true");
    assert(result.data.body === "Cancelled Sunday's shuttle.", "Message is 'Cancelled Sunday\\'s shuttle.'");
    assert(result.data.priority === 2, "Low priority (2)");
    assert(result.data.sound === false, "Silent (sound false)");
    assert(result.data.vibration === false, "Silent (vibration false)");
    assert(result.data.autoClear === 3600000, "autoClear is 3600000 (1hr)");
    assert(result.data.tint === "#4CAF50", "Green tint (confirmation)");
    assert(result.data.group === "uberbot", "Group is 'uberbot'");
    assert(result.data.persistent === false, "Not persistent");
    assert(result.data.buttons.length === 0, "No action buttons");
})();

// ================================================================
// Test 3.5-2: buildSingleCancelConfirmation("tomorrow") contextual variant
// ================================================================
console.log("\n--- Test 3.5-2: buildSingleCancelConfirmation('tomorrow') ---");

(function () {
    var result = notifications.buildSingleCancelConfirmation("tomorrow");
    assert(result.success === true, "buildSingleCancelConfirmation('tomorrow') returns success: true");
    assert(result.data.body === "Cancelled tomorrow's shuttle.", "Message is 'Cancelled tomorrow\\'s shuttle.'");
    assert(result.data.priority === 2, "Low priority (2)");
    assert(result.data.sound === false, "Silent (sound false)");
    assert(result.data.autoClear === 3600000, "autoClear is 3600000 (1hr)");
})();

// ================================================================
// Test 3.5-3: buildWeekCancelConfirmation() payload
// ================================================================
console.log("\n--- Test 3.5-3: buildWeekCancelConfirmation() payload ---");

(function () {
    var result = notifications.buildWeekCancelConfirmation();
    assert(result.success === true, "buildWeekCancelConfirmation() returns success: true");
    assert(result.data.body === "Cancelled all shuttles for next week.", "Message is 'Cancelled all shuttles for next week.'");
    assert(result.data.priority === 2, "Low priority (2)");
    assert(result.data.sound === false, "Silent (sound false)");
    assert(result.data.vibration === false, "Silent (vibration false)");
    assert(result.data.autoClear === 3600000, "autoClear is 3600000 (1hr)");
    assert(result.data.tint === "#4CAF50", "Green tint (confirmation)");
    assert(result.data.group === "uberbot", "Group is 'uberbot'");
    assert(result.data.persistent === false, "Not persistent");
    assert(result.data.buttons.length === 0, "No action buttons");
})();

// ================================================================
// Test 3.5-4: Cancellation payloads include correct notificationId for replacement
// ================================================================
console.log("\n--- Test 3.5-4: Cancellation notificationId for replacement ---");

(function () {
    var singleResult = notifications.buildSingleCancelConfirmation("Sunday");
    assert(singleResult.data.notificationId === notifications.NOTIF_ID_EVENING_REMINDER,
        "Single cancel uses NOTIF_ID_EVENING_REMINDER (replaces evening reminder)");
    assert(singleResult.data.notificationId === 1001,
        "Single cancel notificationId is 1001");

    var weekResult = notifications.buildWeekCancelConfirmation();
    assert(weekResult.data.notificationId === notifications.NOTIF_ID_SATURDAY_CHECKIN,
        "Week cancel uses NOTIF_ID_SATURDAY_CHECKIN (replaces Saturday check-in)");
    assert(weekResult.data.notificationId === 1002,
        "Week cancel notificationId is 1002");
})();

// ================================================================
// Test 3.5-5: autoClear is 3600000 (1 hour) for both single and week cancellations
// ================================================================
console.log("\n--- Test 3.5-5: autoClear 1hr for both cancellation types ---");

(function () {
    var singleResult = notifications.buildSingleCancelConfirmation("Monday");
    var weekResult = notifications.buildWeekCancelConfirmation();

    assert(singleResult.data.autoClear === 3600000, "Single cancel autoClear is 3600000 (1hr)");
    assert(weekResult.data.autoClear === 3600000, "Week cancel autoClear is 3600000 (1hr)");
})();

// ================================================================
// Test 3.5-6: Notification ID constants are exported and correct
// ================================================================
console.log("\n--- Test 3.5-6: Notification ID constants ---");

(function () {
    assert(notifications.NOTIF_ID_EVENING_REMINDER === 1001, "NOTIF_ID_EVENING_REMINDER is 1001");
    assert(notifications.NOTIF_ID_SATURDAY_CHECKIN === 1002, "NOTIF_ID_SATURDAY_CHECKIN is 1002");
    assert(notifications.NOTIF_ID_BOOKING_CONFIRM === 1003, "NOTIF_ID_BOOKING_CONFIRM is 1003");
    assert(notifications.NOTIF_ID_ERROR === 1004, "NOTIF_ID_ERROR is 1004");
})();

// ================================================================
// Test 3.5-7: buildEveningReminder includes notificationId
// ================================================================
console.log("\n--- Test 3.5-7: buildEveningReminder includes notificationId ---");

(function () {
    var booking = { day: "Mon", goTime: "08:00", returnTime: "17:00", status: "booked" };
    var result = notifications.buildEveningReminder(booking);
    assert(result.data.notificationId === 1001,
        "buildEveningReminder() payload includes notificationId 1001");
})();

// ================================================================
// Test 3.5-8: buildSaturdayCheckin includes notificationId
// ================================================================
console.log("\n--- Test 3.5-8: buildSaturdayCheckin includes notificationId ---");

(function () {
    var weekBookings = {
        Sun: { go: { time: "08:00", status: "booked", actualTime: "08:00" } }
    };
    var result = notifications.buildSaturdayCheckin(weekBookings);
    assert(result.data.notificationId === 1002,
        "buildSaturdayCheckin() payload includes notificationId 1002");
})();

// ================================================================
// Test 3.5-9: buildSingleCancelConfirmation edge cases
// ================================================================
console.log("\n--- Test 3.5-9: buildSingleCancelConfirmation edge cases ---");

(function () {
    var nullResult = notifications.buildSingleCancelConfirmation(null);
    assert(nullResult.success === false, "buildSingleCancelConfirmation(null) returns error");

    var emptyResult = notifications.buildSingleCancelConfirmation("");
    assert(emptyResult.success === false, "buildSingleCancelConfirmation('') returns error");

    var numResult = notifications.buildSingleCancelConfirmation(123);
    assert(numResult.success === false, "buildSingleCancelConfirmation(123) returns error");
})();

// ================================================================
// Story 4-2: Problem Notification Tests
// ================================================================

// ================================================================
// Test 4.2-1: buildUIChangeAlert() returns correct title, body, priority, tint, persistent
// ================================================================
console.log("\n--- Test 4.2-1: buildUIChangeAlert() payload ---");

(function () {
    var result = notifications.buildUIChangeAlert();
    assert(result.success === true, "buildUIChangeAlert() returns success: true");
    assert(result.data.title === "UberBot - Action Needed", "Title is 'UberBot - Action Needed'");
    assert(result.data.priority === 4, "High priority (4)");
    assert(result.data.tint === "#F44336", "Red tint");
    assert(result.data.persistent === true, "Persistent flag is true");
    assert(result.data.sound === true, "Alert tone (sound true)");
    assert(result.data.vibration === true, "Vibration enabled");
    assert(result.data.body.indexOf("Problem:") !== -1, "Body contains 'Problem:'");
    assert(result.data.body.indexOf("UberBot:") !== -1, "Body contains 'UberBot:'");
    assert(result.data.body.indexOf("You:") !== -1, "Body contains 'You:'");
    assert(result.data.body.indexOf("Book your shuttle manually today") !== -1, "Body includes manual booking instruction");
    assert(result.data.notificationId === 1004, "buildUIChangeAlert() sets notificationId to NOTIF_ID_ERROR (1004)");
})();

// ================================================================
// Test 4.2-2: buildFallbackAlert() returns correct body with interpolated values
// ================================================================
console.log("\n--- Test 4.2-2: buildFallbackAlert() payload ---");

(function () {
    var result = notifications.buildFallbackAlert("Monday", "8:00am", "7:30am");
    assert(result.success === true, "buildFallbackAlert() returns success: true");
    assert(result.data.body === "8:00am full -- booked 7:30am instead for Monday.", "Body interpolates day, preferred, and actual times");
    assert(result.data.title === "UberBot", "Title is 'UberBot'");
})();

// ================================================================
// Test 4.2-3: buildFallbackAlert() uses amber tint and default priority
// ================================================================
console.log("\n--- Test 4.2-3: buildFallbackAlert() tint and priority ---");

(function () {
    var result = notifications.buildFallbackAlert("Tuesday", "8:00am", "7:30am");
    assert(result.data.tint === "#FFC107", "Amber tint");
    assert(result.data.priority === 3, "Default priority (3)");
    assert(result.data.persistent === false, "Not persistent");
    assert(result.data.sound === false, "Sound is false");
    assert(result.data.vibration === false, "Vibration is false");
})();

// ================================================================
// Test 4.2-4: buildAutomationFailure() includes reason in body
// ================================================================
console.log("\n--- Test 4.2-4: buildAutomationFailure() includes reason ---");

(function () {
    var result = notifications.buildAutomationFailure("App crashed 3 times");
    assert(result.success === true, "buildAutomationFailure() returns success: true");
    assert(result.data.body.indexOf("App crashed 3 times") !== -1, "Body includes the specific failure reason");
    assert(result.data.title === "UberBot - Action Needed", "Title is 'UberBot - Action Needed'");
    assert(result.data.notificationId === 1004, "buildAutomationFailure() sets notificationId to NOTIF_ID_ERROR (1004)");
})();

// ================================================================
// Test 4.2-5: buildAutomationFailure() uses red tint, high priority, persistent
// ================================================================
console.log("\n--- Test 4.2-5: buildAutomationFailure() tint, priority, persistent ---");

(function () {
    var result = notifications.buildAutomationFailure("Network timeout");
    assert(result.data.tint === "#F44336", "Red tint");
    assert(result.data.priority === 4, "High priority (4)");
    assert(result.data.persistent === true, "Persistent flag is true");
    assert(result.data.sound === true, "Alert tone (sound true)");
    assert(result.data.vibration === true, "Vibration enabled");
})();

// ================================================================
// Test 4.2-6: All error builders follow structured format (Problem:, UberBot:, You:)
// ================================================================
console.log("\n--- Test 4.2-6: Structured format compliance ---");

(function () {
    var uiResult = notifications.buildUIChangeAlert();
    var failResult = notifications.buildAutomationFailure("Some error");

    var errorPayloads = [
        { name: "buildUIChangeAlert", payload: uiResult },
        { name: "buildAutomationFailure", payload: failResult }
    ];

    for (var i = 0; i < errorPayloads.length; i++) {
        var body = errorPayloads[i].payload.data.body;
        var name = errorPayloads[i].name;
        assert(body.indexOf("Problem:") !== -1, name + " body contains 'Problem:'");
        assert(body.indexOf("UberBot:") !== -1, name + " body contains 'UberBot:'");
        assert(body.indexOf("You:") !== -1, name + " body contains 'You:'");
    }

    var fallbackResult = notifications.buildFallbackAlert("Monday", "8:00am", "7:30am");
    var fbBody = fallbackResult.data.body;
    assert(fbBody.indexOf("Problem:") === -1, "buildFallbackAlert does NOT use 'Problem:' (conversational format)");
    assert(fbBody.indexOf("UberBot:") === -1, "buildFallbackAlert does NOT use 'UberBot:' (conversational format)");
    assert(fbBody.indexOf("You:") === -1, "buildFallbackAlert does NOT use 'You:' (conversational format)");
})();

// ================================================================
// Test 4.2-R1: Input validation for buildFallbackAlert and buildAutomationFailure
// ================================================================
console.log("\n--- Test 4.2-R1: Input validation edge cases ---");

(function () {
    var nullDay = notifications.buildFallbackAlert(null, "8:00am", "7:30am");
    assert(nullDay.success === false, "buildFallbackAlert(null, ...) returns error");

    var undefTime = notifications.buildFallbackAlert("Monday", undefined, "7:30am");
    assert(undefTime.success === false, "buildFallbackAlert(..., undefined, ...) returns error");

    var numActual = notifications.buildFallbackAlert("Monday", "8:00am", 730);
    assert(numActual.success === false, "buildFallbackAlert(..., ..., number) returns error");

    var nullReason = notifications.buildAutomationFailure(null);
    assert(nullReason.success === false, "buildAutomationFailure(null) returns error");

    var emptyReason = notifications.buildAutomationFailure("");
    assert(emptyReason.success === false, "buildAutomationFailure('') returns error");

    var numReason = notifications.buildAutomationFailure(123);
    assert(numReason.success === false, "buildAutomationFailure(123) returns error");
})();

// ================================================================
// Test 4.2-7: All builders return payload compatible with existing notification pattern
// ================================================================
console.log("\n--- Test 4.2-7: Payload compatibility ---");

(function () {
    var builders = [
        { name: "buildUIChangeAlert", result: notifications.buildUIChangeAlert() },
        { name: "buildFallbackAlert", result: notifications.buildFallbackAlert("Wed", "8:00am", "7:30am") },
        { name: "buildAutomationFailure", result: notifications.buildAutomationFailure("Error") }
    ];

    for (var i = 0; i < builders.length; i++) {
        var r = builders[i].result;
        var n = builders[i].name;
        assert(r.success === true, n + " returns success: true");
        assert(typeof r.data === "object", n + " has data object");
        assert(typeof r.data.title === "string", n + " has string title");
        assert(typeof r.data.body === "string", n + " has string body");
        assert(typeof r.data.priority === "number", n + " has number priority");
        assert(typeof r.data.tint === "string", n + " has string tint");
        assert(typeof r.data.sound === "boolean", n + " has boolean sound");
        assert(typeof r.data.vibration === "boolean", n + " has boolean vibration");
        assert(typeof r.data.persistent === "boolean", n + " has boolean persistent");
        assert(r.data.group === "uberbot", n + " has group 'uberbot'");
    }
})();

// ================================================================
// Story 4-4: Pre-Booking Permission Notification Tests
// ================================================================

// ================================================================
// Test 4.4-1: buildPreBookingPermission() returns correct title, body, tint, buttons
// ================================================================
console.log("\n--- Test 4.4-1: buildPreBookingPermission() payload ---");

(function () {
    var result = notifications.buildPreBookingPermission();
    assert(result.success === true, "buildPreBookingPermission() returns success: true");
    assert(result.data.title === "UberBot", "Title is 'UberBot'");
    assert(result.data.body === "About to book this week's shuttles. Proceed?", "Body matches expected message");
    assert(result.data.tint === "#2196F3", "Blue tint (action-required type)");
    assert(result.data.priority === 3, "Default priority (3)");
    assert(result.data.sound === true, "Sound enabled");
    assert(result.data.vibration === false, "Vibration disabled");
    assert(result.data.buttons.length === 2, "Has 2 buttons");
    assert(result.data.buttons[0].label === "Proceed With Booking", "First button is 'Proceed With Booking'");
    assert(result.data.buttons[0].action === "uberbot_proceed", "First button action is 'uberbot_proceed'");
    assert(result.data.buttons[1].label === "Skip This Week", "Second button is 'Skip This Week'");
    assert(result.data.buttons[1].action === "uberbot_skip", "Second button action is 'uberbot_skip'");
    assert(result.data.notificationId === 4001, "notificationId is 4001 (NOTIF_ID_PREBOOKING)");
    assert(result.data.notificationId === notifications.NOTIF_ID_PREBOOKING, "notificationId matches NOTIF_ID_PREBOOKING constant");
    assert(result.data.timeout === 300000, "timeout is 300000ms (5 minutes)");
    assert(result.data.autoClear === 300000, "autoClear is 300000ms (5 minutes)");
    assert(result.data.group === "uberbot", "Group is 'uberbot'");
})();

// ================================================================
// Test 4.4-2: Skip path updates state.json with lastBookingResult="skipped"
// ================================================================
console.log("\n--- Test 4.4-2: Skip path updates state with 'skipped' ---");

(function () {
    setupTestDir();
    fs.writeFileSync(TEST_STATE_FILE, JSON.stringify({
        currentWeek: {
            Sun: { go: { time: "08:00", status: "booked", actualTime: "08:00" } }
        }
    }, null, 2), "utf8");

    var mainModule = require("../main.js");
    var result = mainModule.dispatch("handle_skip");
    assert(result.success === true, "dispatch('handle_skip') returns success: true");
    assert(result.data.skipped === true, "Result data has skipped: true");

    var updatedState = JSON.parse(fs.readFileSync(TEST_STATE_FILE, "utf8"));
    assert(updatedState.lastBookingResult === "skipped", "state.json lastBookingResult is 'skipped'");
    assert(typeof updatedState.lastBookingTime === "string" && updatedState.lastBookingTime.length > 0,
        "state.json lastBookingTime is set to a non-empty string");

    cleanupTestDir();
})();

// ================================================================
// Test 4.4-3: Skip path sends confirmation notification
// ================================================================
console.log("\n--- Test 4.4-3: Skip path queues confirmation notification ---");

(function () {
    setupTestDir();
    fs.writeFileSync(TEST_STATE_FILE, JSON.stringify({}, null, 2), "utf8");

    var mainModule = require("../main.js");
    mainModule.dispatch("handle_skip");

    var updatedState = JSON.parse(fs.readFileSync(TEST_STATE_FILE, "utf8"));
    assert(updatedState.pendingNotification !== null && updatedState.pendingNotification !== undefined,
        "Skip path writes pendingNotification to state.json");
    assert(updatedState.pendingNotification.title === "UberBot",
        "Skip confirmation title is 'UberBot'");
    assert(updatedState.pendingNotification.body === "Skipped this week's booking. No shuttles will be reserved.",
        "Skip confirmation body matches expected message");
    assert(updatedState.pendingNotification.tint === "#4CAF50",
        "Skip confirmation uses green tint (success style)");
    assert(updatedState.pendingNotification.priority === 2,
        "Skip confirmation has low priority");

    cleanupTestDir();
})();

// ================================================================
// Test 4.4-4: Proceed path triggers booking (does not block)
// ================================================================
console.log("\n--- Test 4.4-4: Proceed path (log_proceed) does not block ---");

(function () {
    var mainModule = require("../main.js");
    var result = mainModule.dispatch("log_proceed");
    assert(result.success === true, "dispatch('log_proceed') returns success: true");
    assert(result.data.action === "log_proceed", "Result action is 'log_proceed'");
})();

// ================================================================
// Test 4.4-5: Timeout (no response) defaults to proceed
// ================================================================
console.log("\n--- Test 4.4-5: No response defaults to proceed (design verification) ---");

(function () {
    setupTestDir();
    fs.writeFileSync(TEST_STATE_FILE, JSON.stringify({}, null, 2), "utf8");

    var mainModule = require("../main.js");
    var result = mainModule.dispatch("prebooking_permission");
    assert(result.success === true, "dispatch('prebooking_permission') returns success: true");
    assert(result.data.sent === true, "Pre-booking permission notification was sent");

    var updatedState = JSON.parse(fs.readFileSync(TEST_STATE_FILE, "utf8"));
    assert(updatedState.pendingNotification !== null,
        "prebooking_permission queues a pendingNotification");
    assert(updatedState.pendingNotification.body === "About to book this week's shuttles. Proceed?",
        "Queued notification has correct body text");

    cleanupTestDir();
})();

// ================================================================
// Test 4.4-6: New actions are recognized
// ================================================================
console.log("\n--- Test 4.4-6: New actions in RECOGNIZED_ACTIONS ---");

(function () {
    var mainModule = require("../main.js");
    assert(mainModule.RECOGNIZED_ACTIONS.indexOf("prebooking_permission") !== -1,
        "'prebooking_permission' is in RECOGNIZED_ACTIONS");
    assert(mainModule.RECOGNIZED_ACTIONS.indexOf("log_proceed") !== -1,
        "'log_proceed' is in RECOGNIZED_ACTIONS");
    assert(mainModule.RECOGNIZED_ACTIONS.indexOf("handle_skip") !== -1,
        "'handle_skip' is in RECOGNIZED_ACTIONS");
})();

// ================================================================
// Test 5.1-1: DAY_ABBREVS centralized from config
// ================================================================
console.log("\n--- Test 5.1-1: DAY_ABBREVS centralized from config ---");

(function () {
    var configModule = require("../config.js");
    assert(Array.isArray(configModule.DAY_ABBREVS), "config.DAY_ABBREVS is an array");
    assert(deepEqual(configModule.DAY_ABBREVS, configModule.DEFAULT_CONFIG.workingDays),
        "config.DAY_ABBREVS matches DEFAULT_CONFIG.workingDays");
    assert(deepEqual(notifications.DAY_ABBREVS, configModule.DAY_ABBREVS),
        "notifications.DAY_ABBREVS re-exports config.DAY_ABBREVS");
})();

// ================================================================
// Test 5.1-2: buildBookingConfirmation sets notificationId
// ================================================================
console.log("\n--- Test 5.1-2: buildBookingConfirmation sets notificationId ---");

(function () {
    var bookingState = {
        lastBookingResult: "success",
        currentWeek: {
            Sun: { go: { time: "08:00", status: "booked", actualTime: "08:00" }, "return": { time: "17:00", status: "booked", actualTime: "17:00" } }
        }
    };
    var result = notifications.buildBookingConfirmation(bookingState);
    assert(result.success === true, "buildBookingConfirmation succeeds");
    assert(result.data.notificationId === 1003,
        "buildBookingConfirmation sets notificationId to NOTIF_ID_BOOKING_CONFIRM (1003)");
})();

// ================================================================
// Test 5.1-3: error() sets notificationId
// ================================================================
console.log("\n--- Test 5.1-3: error() sets notificationId ---");

(function () {
    var result = notifications.error("ignored", "Something went wrong");
    assert(result.success === true, "error() succeeds");
    assert(result.data.notificationId === 1004,
        "error() sets notificationId to NOTIF_ID_ERROR (1004)");
})();

// ================================================================
// Test 5.1-4: accessibilityText uses period-space separator
// ================================================================
console.log("\n--- Test 5.1-4: accessibilityText uses period-space separator ---");

(function () {
    var result = notifications.buildNotification({ title: "Title", body: "Body text" });
    assert(result.success === true, "buildNotification succeeds");
    assert(result.data.accessibilityText === "Title. Body text",
        "accessibilityText uses '. ' separator between title and body");

    var resultWithButtons = notifications.buildNotification({
        title: "Alert",
        body: "Message",
        buttons: [{ label: "Do Something", action: "act" }]
    });
    assert(resultWithButtons.data.accessibilityText === "Alert. Message. Do Something",
        "accessibilityText uses '. ' separator between all parts including buttons");
})();

// ================================================================
// Summary
// ================================================================
console.log("\n========================================");
console.log("Notifications Tests: " + passed + " passed, " + failed + " failed");
console.log("========================================");

if (failed > 0) {
    process.exit(1);
}

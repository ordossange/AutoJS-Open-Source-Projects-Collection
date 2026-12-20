/**
 * test-ui-verify.js — Tests for Story 2.1: UI Verification Layer
 *
 * Run with Node.js: node autojs/test-ui-verify.js
 * Mocks Auto.js globals (id, text) for Node.js unit testing.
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

// Capture console.log output for log verification
var logOutput = [];
var originalLog = console.log;
function captureStart() { logOutput = []; console.log = function (msg) { logOutput.push(msg); }; }
function captureStop() { console.log = originalLog; }

// --- Mock Auto.js Globals ---
// These simulate the Auto.js accessibility API: id("...").findOne(timeout), text("...").findOne(timeout)

var mockIdResults = {};   // { resourceId: returnValue }
var mockTextResults = {};  // { label: returnValue }

function setupMockGlobals() {
    global.id = function (resourceId) {
        return {
            findOne: function (timeout) {
                var result = mockIdResults[resourceId];
                return result !== undefined ? result : null;
            }
        };
    };

    global.text = function (label) {
        return {
            findOne: function (timeout) {
                var result = mockTextResults[label];
                return result !== undefined ? result : null;
            }
        };
    };
}

function clearMocks() {
    mockIdResults = {};
    mockTextResults = {};
}

function removeMockGlobals() {
    delete global.id;
    delete global.text;
}

// Fresh require (clear cache for all related modules)
function freshVerify() {
    delete require.cache[require.resolve("./ui-verify.js")];
    delete require.cache[require.resolve("./ui-elements.js")];
    delete require.cache[require.resolve("./log.js")];
    return require("./ui-verify.js");
}

// Setup mock globals before all tests
setupMockGlobals();

// ============================================================
// Test Suite: find() with ID match (AC #2)
// ============================================================
console.log("\n=== find() with ID match ===\n");

(function () {
    clearMocks();
    var fakeElement = { className: "android.widget.Button", text: "Confirm" };
    mockIdResults["com.ubercab:id/confirm_booking_btn"] = fakeElement;

    var verify = freshVerify();
    captureStart();
    var result = verify.find("confirmButton");
    captureStop();

    assert(result.success === true, "find() returns success:true when ID matches");
    assert(result.data !== undefined, "find() returns data object");
    assert(result.data.element === fakeElement, "find() returns the matched element");
    assert(result.data.matchedBy === "id", "find() reports matchedBy: 'id'");
})();

// ============================================================
// Test Suite: find() with text fallback (AC #3)
// ============================================================
console.log("\n=== find() with text fallback ===\n");

(function () {
    clearMocks();
    // ID returns null, text returns element
    var fakeElement = { className: "android.widget.Button", text: "Confirm" };
    mockIdResults["com.ubercab:id/confirm_booking_btn"] = null;
    mockTextResults["Confirm"] = fakeElement;

    var verify = freshVerify();
    captureStart();
    var result = verify.find("confirmButton");
    captureStop();

    assert(result.success === true, "find() returns success:true on text fallback");
    assert(result.data.element === fakeElement, "find() returns the text-matched element");
    assert(result.data.matchedBy === "text", "find() reports matchedBy: 'text'");

    // Verify WARN was logged
    var hasWarn = false;
    for (var i = 0; i < logOutput.length; i++) {
        if (logOutput[i].indexOf("[WARN]") !== -1 && logOutput[i].indexOf("Text fallback") !== -1) {
            hasWarn = true;
            break;
        }
    }
    assert(hasWarn, "find() logs WARN when text fallback is used");
})();

// ============================================================
// Test Suite: find() with total failure (AC #4)
// ============================================================
console.log("\n=== find() with total failure ===\n");

(function () {
    clearMocks();
    // Both ID and text return null
    mockIdResults["com.ubercab:id/confirm_booking_btn"] = null;
    mockTextResults["Confirm"] = null;

    var verify = freshVerify();
    captureStart();
    var result = verify.find("confirmButton");
    captureStop();

    assert(result.success === false, "find() returns success:false when neither found");
    assert(typeof result.error === "string", "find() returns error message");
    assert(result.error.indexOf("confirmButton") !== -1, "Error message contains element name");

    // Verify ERROR was logged
    var hasError = false;
    for (var i = 0; i < logOutput.length; i++) {
        if (logOutput[i].indexOf("[ERROR]") !== -1 && logOutput[i].indexOf("Element not found") !== -1) {
            hasError = true;
            break;
        }
    }
    assert(hasError, "find() logs ERROR when element not found");
})();

// ============================================================
// Test Suite: find() with unknown element name
// ============================================================
console.log("\n=== find() with unknown element name ===\n");

(function () {
    clearMocks();
    var verify = freshVerify();
    captureStart();
    var result = verify.find("nonExistentElement");
    captureStop();

    assert(result.success === false, "find() returns success:false for unknown element");
    assert(result.error.indexOf("nonExistentElement") !== -1, "Error contains the unknown element name");

    var hasError = false;
    for (var i = 0; i < logOutput.length; i++) {
        if (logOutput[i].indexOf("[ERROR]") !== -1 && logOutput[i].indexOf("Element not found") !== -1) {
            hasError = true;
            break;
        }
    }
    assert(hasError, "find() logs ERROR for element not in map");
})();

// ============================================================
// Test Suite: find() with ID exception (falls through to text)
// ============================================================
console.log("\n=== find() with ID exception ===\n");

(function () {
    clearMocks();
    var fakeElement = { className: "android.widget.Button", text: "Confirm" };

    // Make id() throw for this resource
    var origId = global.id;
    global.id = function (resourceId) {
        return {
            findOne: function () { throw new Error("Accessibility service unavailable"); }
        };
    };
    mockTextResults["Confirm"] = fakeElement;

    var verify = freshVerify();
    captureStart();
    var result = verify.find("confirmButton");
    captureStop();

    assert(result.success === true, "find() succeeds via text when ID throws");
    assert(result.data.matchedBy === "text", "find() falls back to text after ID exception");

    global.id = origId;
})();

// ============================================================
// Test Suite: waitForElement timeout behavior
// ============================================================
console.log("\n=== waitForElement timeout behavior ===\n");

(function () {
    clearMocks();
    var fakeElement = { className: "android.widget.TextView", text: "Home" };
    mockIdResults["com.ubercab:id/bottom_nav_home"] = fakeElement;

    var verify = freshVerify();
    captureStart();
    var result = verify.waitForElement("homeTab", 3000);
    captureStop();

    assert(result.success === true, "waitForElement returns success when element found");
    assert(result.data.element === fakeElement, "waitForElement returns the found element");
})();

(function () {
    clearMocks();
    // Nothing found
    var verify = freshVerify();
    captureStart();
    var result = verify.waitForElement("homeTab", 1000);
    captureStop();

    assert(result.success === false, "waitForElement returns failure when element not found");
    assert(typeof result.error === "string", "waitForElement returns error message on timeout");
})();

// ============================================================
// Test Suite: waitForElement uses default timeout
// ============================================================
console.log("\n=== waitForElement default timeout ===\n");

(function () {
    clearMocks();
    var verify = freshVerify();
    assert(verify._getDefaultTimeout() === 5000, "Default timeout is 5000ms");

    verify._setDefaultTimeout(2000);
    assert(verify._getDefaultTimeout() === 2000, "Timeout can be changed via _setDefaultTimeout");

    // Reset
    verify._setDefaultTimeout(5000);
})();

// ============================================================
// Test Suite: verifyScreen with all found
// ============================================================
console.log("\n=== verifyScreen - all found ===\n");

(function () {
    clearMocks();
    mockIdResults["com.ubercab:id/bottom_nav_home"] = { text: "Home" };
    mockIdResults["com.ubercab:id/bottom_nav_shuttle"] = { text: "Shuttle" };

    var verify = freshVerify();
    captureStart();
    var result = verify.verifyScreen(["homeTab", "shuttleTab"]);
    captureStop();

    assert(result.success === true, "verifyScreen succeeds when all elements found");
    assert(result.data.found.length === 2, "verifyScreen reports 2 found elements");
    assert(result.data.missing.length === 0, "verifyScreen reports 0 missing elements");
})();

// ============================================================
// Test Suite: verifyScreen with mixed found/not-found
// ============================================================
console.log("\n=== verifyScreen - mixed results ===\n");

(function () {
    clearMocks();
    mockIdResults["com.ubercab:id/bottom_nav_home"] = { text: "Home" };
    // shuttleTab NOT mocked — will be missing

    var verify = freshVerify();
    captureStart();
    var result = verify.verifyScreen(["homeTab", "shuttleTab"]);
    captureStop();

    assert(result.success === false, "verifyScreen fails when some elements missing");
    assert(result.data.found.length === 1, "verifyScreen reports 1 found element");
    assert(result.data.missing.length === 1, "verifyScreen reports 1 missing element");
    assert(result.data.missing[0] === "shuttleTab", "verifyScreen identifies shuttleTab as missing");
    assert(typeof result.error === "string", "verifyScreen provides error message");
})();

// ============================================================
// Test Suite: verifyScreen with invalid input
// ============================================================
console.log("\n=== verifyScreen - invalid input ===\n");

(function () {
    clearMocks();
    var verify = freshVerify();

    var r1 = verify.verifyScreen(null);
    assert(r1.success === false, "verifyScreen fails on null input");

    var r2 = verify.verifyScreen([]);
    assert(r2.success === false, "verifyScreen fails on empty array");

    var r3 = verify.verifyScreen("notAnArray");
    assert(r3.success === false, "verifyScreen fails on non-array input");
})();

// ============================================================
// Test Suite: Pure verification — no tap actions (AC #5)
// ============================================================
console.log("\n=== Pure verification — no tap actions ===\n");

(function () {
    var verify = freshVerify();
    var exports = Object.keys(verify);

    // Check that no exported function name suggests tapping
    var tapRelated = ["tap", "click", "press", "swipe", "scroll", "longClick"];
    var hasTapAction = false;
    var found = [];

    for (var i = 0; i < exports.length; i++) {
        for (var j = 0; j < tapRelated.length; j++) {
            if (exports[i].toLowerCase().indexOf(tapRelated[j]) !== -1) {
                hasTapAction = true;
                found.push(exports[i]);
            }
        }
    }

    assert(!hasTapAction, "No exported function suggests tap/click actions" +
        (found.length > 0 ? " — FOUND: " + found.join(", ") : ""));
})();

// ============================================================
// Test Suite: Return structure consistency
// ============================================================
console.log("\n=== Return structure consistency ===\n");

(function () {
    clearMocks();
    var fakeElement = { text: "Confirm" };
    mockIdResults["com.ubercab:id/confirm_booking_btn"] = fakeElement;

    var verify = freshVerify();

    // Success case
    captureStart();
    var success = verify.find("confirmButton");
    captureStop();
    assert(typeof success.success === "boolean", "Success result has boolean 'success' field");
    assert(success.data !== undefined, "Success result has 'data' field");
    assert(success.error === undefined, "Success result has no 'error' field");

    // Failure case
    clearMocks();
    verify = freshVerify();
    captureStart();
    var failure = verify.find("confirmButton");
    captureStop();
    assert(typeof failure.success === "boolean", "Failure result has boolean 'success' field");
    assert(typeof failure.error === "string", "Failure result has string 'error' field");
})();

// ============================================================
// Test Suite: Timeout validation (review patch)
// ============================================================
console.log("\n=== Timeout validation ===\n");

(function () {
    clearMocks();
    var fakeElement = { text: "Home" };
    mockIdResults["com.ubercab:id/bottom_nav_home"] = fakeElement;

    var verify = freshVerify();

    // NaN timeout defaults to DEFAULT_FIND_TIMEOUT
    captureStart();
    var r1 = verify.find("homeTab", NaN);
    captureStop();
    assert(r1.success === true, "find() handles NaN timeout (uses default)");

    // String timeout defaults to DEFAULT_FIND_TIMEOUT
    captureStart();
    var r2 = verify.find("homeTab", "notanumber");
    captureStop();
    assert(r2.success === true, "find() handles string timeout (uses default)");

    // Negative timeout clamped to 0
    captureStart();
    var r3 = verify.find("homeTab", -100);
    captureStop();
    assert(r3.success === true, "find() handles negative timeout (clamped to 0)");
})();

// ============================================================
// Test Suite: No-text-fallback WARN logging (review patch)
// ============================================================
console.log("\n=== No-text-fallback WARN ===\n");

(function () {
    clearMocks();
    // timeSlotOption has text: "" — no text fallback possible
    // ID also fails
    mockIdResults["com.ubercab:id/time_slot_option"] = null;

    var verify = freshVerify();
    captureStart();
    var result = verify.find("timeSlotOption");
    captureStop();

    assert(result.success === false, "find() fails for element with empty text and no ID match");

    var hasNoFallbackWarn = false;
    for (var i = 0; i < logOutput.length; i++) {
        if (logOutput[i].indexOf("[WARN]") !== -1 && logOutput[i].indexOf("No text fallback") !== -1) {
            hasNoFallbackWarn = true;
            break;
        }
    }
    assert(hasNoFallbackWarn, "find() logs WARN when no text fallback is defined");
})();

// ============================================================
// Test Suite: ID exception logs WARN (review patch)
// ============================================================
console.log("\n=== ID exception WARN logging ===\n");

(function () {
    clearMocks();
    var fakeElement = { text: "Confirm" };
    var origId = global.id;
    global.id = function () {
        return { findOne: function () { throw new Error("Service crashed"); } };
    };
    mockTextResults["Confirm"] = fakeElement;

    var verify = freshVerify();
    captureStart();
    var result = verify.find("confirmButton");
    captureStop();

    assert(result.success === true, "find() still succeeds after ID exception");

    var hasExceptionWarn = false;
    for (var i = 0; i < logOutput.length; i++) {
        if (logOutput[i].indexOf("[WARN]") !== -1 && logOutput[i].indexOf("ID lookup exception") !== -1) {
            hasExceptionWarn = true;
            break;
        }
    }
    assert(hasExceptionWarn, "find() logs WARN with exception details on ID failure");

    global.id = origId;
})();

// ============================================================
// Test Suite: verifyScreen validates entry types (review patch)
// ============================================================
console.log("\n=== verifyScreen entry type validation ===\n");

(function () {
    clearMocks();
    mockIdResults["com.ubercab:id/bottom_nav_home"] = { text: "Home" };

    var verify = freshVerify();
    captureStart();
    var result = verify.verifyScreen(["homeTab", null, 123, ""]);
    captureStop();

    assert(result.success === false, "verifyScreen fails when some entries are invalid types");
    assert(result.data.found.length === 1, "verifyScreen finds valid elements");
    assert(result.data.missing.length === 3, "verifyScreen reports invalid entries as missing");
})();

// ============================================================
// Test Suite: Element map immutability (review patch)
// ============================================================
console.log("\n=== Element map immutability ===\n");

(function () {
    var elements = require("./ui-elements.js");

    // Try to mutate top-level
    elements.newElement = { id: "x", text: "x", description: "x" };
    var keys = Object.keys(elements);
    assert(keys.indexOf("newElement") === -1, "Cannot add new elements to frozen map");

    // Try to mutate nested
    var origId = elements.homeTab.id;
    elements.homeTab.id = "tampered";
    assert(elements.homeTab.id === origId, "Cannot mutate nested element properties");
})();

// ============================================================
// Cleanup
// ============================================================
removeMockGlobals();

// ============================================================
// Results
// ============================================================
console.log("\n=== Results ===");
console.log("Passed: " + passed);
console.log("Failed: " + failed);
console.log("Total:  " + (passed + failed));

if (failed > 0) {
    console.log("\nSOME TESTS FAILED");
    process.exit(1);
} else {
    console.log("\nALL TESTS PASSED");
}

/**
 * test-ui-elements.js — Tests for Story 2.1: UI Element Map
 *
 * Run with Node.js: node autojs/test-ui-elements.js
 * Validates element map structure: every entry must have id, text, description.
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

// Fresh require
function freshElements() {
    delete require.cache[require.resolve("./ui-elements.js")];
    return require("./ui-elements.js");
}

// ============================================================
// Test Suite: UI Elements Map Structure
// ============================================================
console.log("\n=== UI Elements Map Structure ===\n");

(function () {
    var elements = freshElements();

    // Module exports an object
    assert(typeof elements === "object" && elements !== null, "ui-elements.js exports an object");
    assert(!Array.isArray(elements), "ui-elements.js export is not an array");

    // Has at least some elements
    var keys = Object.keys(elements);
    assert(keys.length > 0, "Element map contains at least one element");

    // Every element has required fields: id, text, description
    var allValid = true;
    var invalidElements = [];

    for (var i = 0; i < keys.length; i++) {
        var key = keys[i];
        var el = elements[key];

        if (typeof el !== "object" || el === null) {
            allValid = false;
            invalidElements.push(key + " (not an object)");
            continue;
        }
        if (typeof el.id !== "string") {
            allValid = false;
            invalidElements.push(key + " (missing or invalid id)");
        }
        if (typeof el.text !== "string") {
            allValid = false;
            invalidElements.push(key + " (missing or invalid text)");
        }
        if (typeof el.description !== "string") {
            allValid = false;
            invalidElements.push(key + " (missing or invalid description)");
        }
    }

    assert(allValid, "Every element has id (string), text (string), description (string)" +
        (invalidElements.length > 0 ? " — INVALID: " + invalidElements.join(", ") : ""));
})();

// ============================================================
// Test Suite: Element IDs follow expected pattern
// ============================================================
console.log("\n=== Element ID Patterns ===\n");

(function () {
    var elements = freshElements();
    var keys = Object.keys(elements);
    var allFollowPattern = true;
    var badIds = [];

    for (var i = 0; i < keys.length; i++) {
        var el = elements[keys[i]];
        if (el.id && el.id.indexOf("com.ubercab:id/") !== 0) {
            allFollowPattern = false;
            badIds.push(keys[i] + " (" + el.id + ")");
        }
    }

    assert(allFollowPattern, "All element IDs follow com.ubercab:id/ pattern" +
        (badIds.length > 0 ? " — BAD: " + badIds.join(", ") : ""));
})();

// ============================================================
// Test Suite: Expected element groups exist
// ============================================================
console.log("\n=== Expected Element Groups ===\n");

(function () {
    var elements = freshElements();

    // Navigation elements
    assert(elements.homeTab !== undefined, "homeTab element exists");
    assert(elements.shuttleTab !== undefined, "shuttleTab element exists");

    // Day selectors
    assert(elements.daySunday !== undefined, "daySunday element exists");
    assert(elements.dayMonday !== undefined, "dayMonday element exists");
    assert(elements.dayTuesday !== undefined, "dayTuesday element exists");
    assert(elements.dayWednesday !== undefined, "dayWednesday element exists");
    assert(elements.dayThursday !== undefined, "dayThursday element exists");

    // Time slots
    assert(elements.morningSlot !== undefined, "morningSlot element exists");
    assert(elements.eveningSlot !== undefined, "eveningSlot element exists");

    // Booking actions
    assert(elements.confirmButton !== undefined, "confirmButton element exists");
    assert(elements.cancelButton !== undefined, "cancelButton element exists");
    assert(elements.bookRideButton !== undefined, "bookRideButton element exists");
})();

// ============================================================
// Test Suite: Pure data — no functions, no logic
// ============================================================
console.log("\n=== Pure Data Validation ===\n");

(function () {
    var elements = freshElements();
    var keys = Object.keys(elements);
    var hasFunctions = false;
    var functionKeys = [];

    for (var i = 0; i < keys.length; i++) {
        var val = elements[keys[i]];
        if (typeof val === "function") {
            hasFunctions = true;
            functionKeys.push(keys[i]);
        }
        if (typeof val === "object" && val !== null) {
            var subKeys = Object.keys(val);
            for (var j = 0; j < subKeys.length; j++) {
                if (typeof val[subKeys[j]] === "function") {
                    hasFunctions = true;
                    functionKeys.push(keys[i] + "." + subKeys[j]);
                }
            }
        }
    }

    assert(!hasFunctions, "Element map contains no functions (pure data)" +
        (functionKeys.length > 0 ? " — FOUND: " + functionKeys.join(", ") : ""));
})();

// ============================================================
// Test Suite: Description fields are non-empty
// ============================================================
console.log("\n=== Description Fields ===\n");

(function () {
    var elements = freshElements();
    var keys = Object.keys(elements);
    var allNonEmpty = true;
    var emptyDescs = [];

    for (var i = 0; i < keys.length; i++) {
        var el = elements[keys[i]];
        if (typeof el.description === "string" && el.description.trim() === "") {
            allNonEmpty = false;
            emptyDescs.push(keys[i]);
        }
    }

    assert(allNonEmpty, "All elements have non-empty descriptions" +
        (emptyDescs.length > 0 ? " — EMPTY: " + emptyDescs.join(", ") : ""));
})();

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

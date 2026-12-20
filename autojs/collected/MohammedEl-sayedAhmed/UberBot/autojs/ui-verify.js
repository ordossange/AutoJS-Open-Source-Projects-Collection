/**
 * ui-verify.js — UI element verification layer
 *
 * Hybrid verification strategy: resource ID first, text match second.
 * Pure verification — NEVER performs tap/click actions.
 * Returns standardized { success, data/error } responses.
 *
 * Depends on: ui-elements.js, log.js
 */

var elements = require("./ui-elements.js");
var logger = require("./log.js");

var MODULE_NAME = "ui-verify";
var DEFAULT_FIND_TIMEOUT = 5000;

// --- Public API ---

/**
 * Find a UI element by name using hybrid strategy: ID first, text fallback.
 *
 * @param {string} elementName - Key in ui-elements.js map
 * @param {number} [timeout] - Lookup timeout in ms (default 5000)
 * @returns {{ success: boolean, data?: { element: object, matchedBy: string }, error?: string }}
 */
function find(elementName, timeout) {
    if (timeout === undefined || timeout === null || typeof timeout !== "number" || timeout !== timeout) {
        timeout = DEFAULT_FIND_TIMEOUT;
    }
    if (timeout < 0) { timeout = 0; }

    // Look up element definition from the map
    var elementDef = elements[elementName];
    if (!elementDef) {
        var msg = "Element not found: " + elementName;
        logger.log("ERROR", MODULE_NAME, msg);
        return { success: false, error: msg };
    }

    // Try resource ID first
    if (elementDef.id) {
        try {
            var byId = id(elementDef.id).findOne(timeout);
            if (byId) {
                return { success: true, data: { element: byId, matchedBy: "id" } };
            }
        } catch (e) {
            logger.log("WARN", MODULE_NAME, "ID lookup exception for " + elementName + ": " + (e.message || e));
        }
    }

    // Fall back to text match
    if (elementDef.text) {
        try {
            var byText = text(elementDef.text).findOne(timeout);
            if (byText) {
                logger.log("WARN", MODULE_NAME, "Text fallback used for: " + elementName + " (ID: " + elementDef.id + ")");
                return { success: true, data: { element: byText, matchedBy: "text" } };
            }
        } catch (e) {
            logger.log("WARN", MODULE_NAME, "Text lookup exception for " + elementName + ": " + (e.message || e));
        }
    } else {
        logger.log("WARN", MODULE_NAME, "No text fallback defined for: " + elementName);
    }

    // Neither found
    var errorMsg = "Element not found: " + elementName;
    logger.log("ERROR", MODULE_NAME, errorMsg);
    return { success: false, error: errorMsg };
}

/**
 * Wait for a UI element to appear within a configurable timeout.
 *
 * @param {string} elementName - Key in ui-elements.js map
 * @param {number} [timeout] - Max wait time in ms (default 5000)
 * @returns {{ success: boolean, data?: { element: object, matchedBy: string }, error?: string }}
 */
function waitForElement(elementName, timeout) {
    if (timeout === undefined || timeout === null) {
        timeout = DEFAULT_FIND_TIMEOUT;
    }
    return find(elementName, timeout);
}

/**
 * Verify that multiple expected elements are present on screen.
 *
 * @param {string[]} expectedElements - Array of element names to verify
 * @returns {{ success: boolean, data?: { found: string[], missing: string[] }, error?: string }}
 */
function verifyScreen(expectedElements) {
    if (!expectedElements || !Array.isArray(expectedElements) || expectedElements.length === 0) {
        return { success: false, error: "expectedElements must be a non-empty array" };
    }

    var found = [];
    var missing = [];

    for (var i = 0; i < expectedElements.length; i++) {
        if (typeof expectedElements[i] !== "string" || expectedElements[i] === "") {
            missing.push(String(expectedElements[i]));
            continue;
        }
        var result = find(expectedElements[i]);
        if (result.success) {
            found.push(expectedElements[i]);
        } else {
            missing.push(expectedElements[i]);
        }
    }

    if (missing.length > 0) {
        logger.log("ERROR", MODULE_NAME, "Screen verification failed. Missing: " + missing.join(", "));
        return { success: false, data: { found: found, missing: missing }, error: "Missing elements: " + missing.join(", ") };
    }

    return { success: true, data: { found: found, missing: [] } };
}

// --- Test helpers (not for production use) ---

function _setDefaultTimeout(ms) { DEFAULT_FIND_TIMEOUT = ms; }
function _getDefaultTimeout() { return DEFAULT_FIND_TIMEOUT; }

module.exports = {
    find: find,
    waitForElement: waitForElement,
    verifyScreen: verifyScreen,
    _setDefaultTimeout: _setDefaultTimeout,
    _getDefaultTimeout: _getDefaultTimeout
};

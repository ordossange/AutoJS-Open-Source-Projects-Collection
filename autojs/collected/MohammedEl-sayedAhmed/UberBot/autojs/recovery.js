/**
 * recovery.js — Error recovery module
 *
 * Kills the Uber app and manages retry logic. When a booking step fails,
 * this module force-closes Uber, increments the attempt counter, and
 * signals whether to retry or give up (after MAX_RETRIES).
 *
 * Dependencies: state.js, log.js
 * Called BY booking.js — never calls booking.js (no circular deps).
 */

var state = require("./state.js");
var logger = require("./log.js");

var MODULE_NAME = "recovery";
var MAX_RETRIES = 3;
var RECOVERY_DELAY_MS = 3000;

// --- Dual-environment platform abstraction ---

var platform = (function () {
    if (typeof app !== "undefined" && app.forceStop) {
        // Auto.js environment
        return {
            forceStop: function (pkg) { app.forceStop(pkg); },
            sleep: function (ms) { sleep(ms); }
        };
    } else {
        // Node.js environment — mockable stubs
        return {
            forceStop: function () { /* no-op in Node.js */ },
            sleep: function () { /* no-op in Node.js */ }
        };
    }
})();

/**
 * Attempt recovery after a failed booking step.
 * Force-closes Uber, increments attempt counter, waits, then signals retry.
 * Returns failure if max retries exceeded.
 *
 * @param {string} failedStep — name of the step that failed
 * @returns {{ success: boolean, data?: object, error?: string }}
 */
function attemptRecovery(failedStep) {
    // Read current retry state
    var currentState = state.read();
    var retryState = currentState.retryState || { attemptCount: 0, failedStep: null };
    var attemptCount = retryState.attemptCount || 0;

    // Check if max retries already reached
    if (attemptCount >= MAX_RETRIES) {
        logger.log("ERROR", MODULE_NAME, "Recovery: Max retries (" + MAX_RETRIES + ") exceeded on step: " + failedStep);
        return {
            success: false,
            error: "Max retries exceeded",
            data: { shouldRetry: false, attemptCount: MAX_RETRIES }
        };
    }

    // Force-close Uber
    try {
        platform.forceStop("com.ubercab");
    } catch (e) {
        logger.log("ERROR", MODULE_NAME, "Recovery: forceStop failed: " + e.message);
        return { success: false, error: "forceStop failed: " + e.message };
    }

    // Increment attempt count and record failed step
    var newAttemptCount = attemptCount + 1;
    var updateResult = state.update({
        retryState: {
            attemptCount: newAttemptCount,
            failedStep: failedStep
        }
    });

    if (!updateResult.success) {
        logger.log("ERROR", MODULE_NAME, "Recovery: Failed to update state: " + updateResult.error);
        return { success: false, error: "State update failed: " + updateResult.error };
    }

    // Wait before signaling ready
    platform.sleep(RECOVERY_DELAY_MS);

    logger.log("INFO", MODULE_NAME, "Recovery: Uber force-closed, ready to retry (attempt " + newAttemptCount + "/" + MAX_RETRIES + ")");

    return {
        success: true,
        data: { shouldRetry: true, attemptCount: newAttemptCount }
    };
}

/**
 * Reset attempt counter after a successful booking cycle.
 * @returns {{ success: boolean, error?: string }}
 */
function resetAttempts() {
    var updateResult = state.update({
        retryState: {
            attemptCount: 0,
            failedStep: null
        }
    });

    if (!updateResult.success) {
        logger.log("ERROR", MODULE_NAME, "Recovery: Failed to reset attempts: " + updateResult.error);
        return { success: false, error: updateResult.error };
    }

    logger.log("INFO", MODULE_NAME, "Recovery: Attempt counter reset");
    return { success: true, data: null };
}

// --- Test helpers ---

function _setPlatform(mockPlatform) { platform = mockPlatform; }
function _getConstants() { return { MAX_RETRIES: MAX_RETRIES, RECOVERY_DELAY_MS: RECOVERY_DELAY_MS }; }

module.exports = {
    attemptRecovery: attemptRecovery,
    resetAttempts: resetAttempts,
    _setPlatform: _setPlatform,
    _getConstants: _getConstants
};

/**
 * retry.js — Network retry module
 *
 * Wraps operations with automatic retry logic for transient failures.
 * Retries every 2 minutes for up to 30 minutes (15 attempts).
 * Sends notifications on first failure and on exhaustion.
 */

var logger = require("./log.js");
var notifications = require("./notifications.js");

var MODULE_NAME = "retry";

var RETRY_INTERVAL_MS = 120000;  // 2 minutes
var MAX_RETRIES = 15;            // 30 minutes / 2 minutes
var RETRY_TOLERANCE_MS = 10000;  // +/-10 seconds

// Dual-environment sleep abstraction
var _sleep = (function () {
    if (typeof sleep === "function") {
        // Auto.js environment — blocking sleep is available globally
        return function (ms) { sleep(ms); };
    } else {
        // Node.js environment — busy-wait stub (tests should override via _setSleep)
        return function (ms) {
            var end = Date.now() + ms;
            while (Date.now() < end) { /* busy wait */ }
        };
    }
})();

/**
 * Execute an operation, retrying on failure.
 *
 * @param {function} operation - Function returning { success, data/error } or throwing
 * @returns {{ success: boolean, data?: *, error?: string, retriesNeeded?: number, attempts?: number }}
 */
function withRetry(operation) {
    try {
        // Attempt 1 (initial)
        var result = executeOperation(operation);

        if (result.success) {
            return { success: true, data: result.data, retriesNeeded: 0 };
        }

        // First failure — send informational notification
        var firstFailNotif = notifications.buildNotification({
            title: "UberBot",
            body: "No internet. Retrying every 2min for up to 30min.",
            priority: notifications.PRIORITY_DEFAULT,
            tint: notifications.TINT_AMBER,
            sound: true,
            vibration: false
        });
        if (firstFailNotif.success) {
            notifications.send(firstFailNotif);
        }

        logger.log("INFO", MODULE_NAME, "Attempt 1/15 failed — starting retry cycle");

        // Retry loop: attempts 2 through MAX_RETRIES
        for (var attempt = 2; attempt <= MAX_RETRIES; attempt++) {
            var sleepDuration = calcSleepDuration(result.operationDuration);
            _sleep(sleepDuration);

            logger.log("INFO", MODULE_NAME, "Attempt " + attempt + "/" + MAX_RETRIES + " — retrying operation");

            result = executeOperation(operation);

            if (result.success) {
                logger.log("INFO", MODULE_NAME, "Operation succeeded on attempt " + attempt);
                return { success: true, data: result.data, retriesNeeded: attempt - 1 };
            }
        }

        // All attempts exhausted
        logger.log("ERROR", MODULE_NAME, "All " + MAX_RETRIES + " retry attempts exhausted over 30-minute window");

        var exhaustionNotif = notifications.error(
            "UberBot - Action Needed",
            "Problem: Network unavailable for 30 minutes. UberBot: Retried 15 times. You: Book your shuttle manually today."
        );
        if (exhaustionNotif.success) {
            notifications.send(exhaustionNotif);
        }

        return { success: false, error: "Retries exhausted after 30 minutes", attempts: MAX_RETRIES };
    } catch (e) {
        return { success: false, error: "Unexpected error in retry: " + e.message };
    }
}

/**
 * Execute an operation safely, catching thrown errors.
 * @param {function} operation
 * @returns {{ success: boolean, data?: *, error?: string, operationDuration: number }}
 */
function executeOperation(operation) {
    var start = Date.now();
    try {
        var result = operation();
        var duration = Date.now() - start;

        if (result && result.success === false) {
            return { success: false, error: result.error || "Operation failed", operationDuration: duration };
        }

        var data = (result && result.data !== undefined) ? result.data : result;
        return { success: true, data: data, operationDuration: duration };
    } catch (e) {
        var duration2 = Date.now() - start;
        return { success: false, error: e.message, operationDuration: duration2 };
    }
}

/**
 * Calculate sleep duration, subtracting operation time from the interval.
 * Clamps to minimum 0.
 * @param {number} operationDuration - How long the operation took in ms
 * @returns {number} Sleep duration in ms
 */
function calcSleepDuration(operationDuration) {
    var adjusted = RETRY_INTERVAL_MS - (operationDuration || 0);
    return adjusted > 0 ? adjusted : 0;
}

// --- Test helpers ---

function _setSleep(fn) { _sleep = fn; }
function _getSleep() { return _sleep; }

module.exports = {
    withRetry: withRetry,
    RETRY_INTERVAL_MS: RETRY_INTERVAL_MS,
    MAX_RETRIES: MAX_RETRIES,
    RETRY_TOLERANCE_MS: RETRY_TOLERANCE_MS,
    _setSleep: _setSleep,
    _getSleep: _getSleep
};

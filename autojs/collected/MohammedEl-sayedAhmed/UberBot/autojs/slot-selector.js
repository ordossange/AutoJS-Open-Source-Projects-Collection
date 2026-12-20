/**
 * slot-selector.js — Pure slot selection logic
 *
 * Receives slot data as arguments, returns selection decisions.
 * No UI interaction, no state, no recovery.
 *
 * Dependencies: log.js (for warn/error logging only)
 */

var logger = require("./log.js");

var MODULE_NAME = "SlotSelector";

/**
 * Select the best available slot for the given preferred time.
 *
 * - If preferredTime is in availableSlots, select it (fallback: false).
 * - If not, select the earliest available slot (fallback: true).
 * - If no slots, return error.
 *
 * @param {string} preferredTime - Preferred time in HH:MM format (e.g., "08:00")
 * @param {string[]} availableSlots - Array of available time strings
 * @param {string} [day] - Day label for error messages
 * @returns {{ success: boolean, data?: { selectedTime: string, fallback: boolean, preferredTime?: string }, error?: string }}
 */
function selectSlot(preferredTime, availableSlots, day) {
    var dayLabel = day || "unknown";

    // No slots available
    if (!availableSlots || !Array.isArray(availableSlots) || availableSlots.length === 0) {
        var errorMsg = "No slots available for " + dayLabel;
        logger.log("ERROR", MODULE_NAME, errorMsg);
        return { success: false, error: errorMsg };
    }

    // Check if preferred time is available
    for (var i = 0; i < availableSlots.length; i++) {
        if (availableSlots[i] === preferredTime) {
            return {
                success: true,
                data: { selectedTime: preferredTime, fallback: false }
            };
        }
    }

    // Preferred not found — select earliest
    var sorted = availableSlots.slice().sort();
    var earliest = sorted[0];

    logger.log("WARN", MODULE_NAME, "Preferred time " + preferredTime + " unavailable, falling back to " + earliest);

    return {
        success: true,
        data: { selectedTime: earliest, fallback: true, preferredTime: preferredTime }
    };
}

module.exports = {
    selectSlot: selectSlot
};

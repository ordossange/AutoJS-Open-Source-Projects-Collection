/**
 * config.js — Configuration module
 *
 * Bridges the scheduler (Automate) to Autox.js modules.
 * Reads action from a JSON file or engine intent extras.
 * Reads user config from a JSON file, with sensible defaults and validation.
 */

var logger = require("./log.js");

var MODULE_NAME = "config";

var DEFAULTS = {
    workingDays: ["Sun", "Mon", "Tue", "Wed", "Thu"],
    goTime: "08:00",
    returnTime: "17:00",
    pickupStop: "",
    dropoffStop: "",
    eveningReminderTime: "21:00",
    morningDismissTime: "06:00",
    saturdayCheckinTime: "10:00",
    saturdayDismissTime: "23:59",
    rideCheckEnabled: true
};

var DEFAULT_CONFIG = Object.freeze(JSON.parse(JSON.stringify(DEFAULTS)));

// Canonical list of working day abbreviations — import this instead of hardcoding
var DAY_ABBREVS = DEFAULT_CONFIG.workingDays;

var CONFIG_FILE_PATH = "/sdcard/Scripts/autojs/ubot-config.json";
var ACTION_FILE_PATH = "/sdcard/Scripts/autojs/ubot-action.json";

var TIME_PATTERN = /^([01]\d|2[0-3]):[0-5]\d$/;

/**
 * Read the config JSON file from disk.
 * Uses Auto.js files API on device, falls back to Node.js fs for testing.
 * @returns {{ success: boolean, data?: object, error?: string }}
 */
function readConfigFile() {
    try {
        var content = null;

        // Try Auto.js files API first (on-device)
        if (typeof files !== "undefined" && files.exists && files.read) {
            if (!files.exists(CONFIG_FILE_PATH)) {
                return { success: false, error: "Config file not found: " + CONFIG_FILE_PATH };
            }
            content = files.read(CONFIG_FILE_PATH);
        } else {
            // Fall back to Node.js fs (testing environment)
            var fs = require("fs");
            if (!fs.existsSync(CONFIG_FILE_PATH)) {
                return { success: false, error: "Config file not found: " + CONFIG_FILE_PATH };
            }
            content = fs.readFileSync(CONFIG_FILE_PATH, "utf8");
        }

        var parsed = JSON.parse(content);
        return { success: true, data: parsed };
    } catch (e) {
        return { success: false, error: "Failed to read config file: " + e.message };
    }
}

/**
 * Validate that a time string is in HH:MM format.
 * @param {string} value
 * @returns {boolean}
 */
function isValidTime(value) {
    return typeof value === "string" && TIME_PATTERN.test(value);
}

/**
 * Parse a comma-separated string into an array of trimmed strings.
 * Returns null if parsing fails.
 * @param {*} value
 * @returns {string[]|null}
 */
function parseWorkingDays(value) {
    if (typeof value !== "string" || value.trim() === "") {
        return null;
    }
    var days = value.split(",");
    var result = [];
    for (var i = 0; i < days.length; i++) {
        var trimmed = days[i].trim();
        if (trimmed !== "") {
            result.push(trimmed);
        }
    }
    return result.length > 0 ? result : null;
}

/**
 * Load configuration from the JSON config file with defaults and validation.
 * Reads fresh each time — no caching across runs.
 * @returns {{ success: boolean, data?: object, error?: string }}
 */
function loadConfig() {
    var config = JSON.parse(JSON.stringify(DEFAULTS));

    var fileResult = readConfigFile();

    if (!fileResult.success) {
        logger.log("WARN", MODULE_NAME, "Config file unavailable: " + fileResult.error + " — using all defaults");
        return { success: true, data: config };
    }

    var raw = fileResult.data;

    // workingDays — parse from comma-separated string
    if (raw.workingDays !== undefined && raw.workingDays !== null && raw.workingDays !== "") {
        if (Array.isArray(raw.workingDays)) {
            config.workingDays = raw.workingDays;
        } else {
            var parsed = parseWorkingDays(raw.workingDays);
            if (parsed) {
                config.workingDays = parsed;
            } else {
                logger.log("WARN", MODULE_NAME, "Invalid workingDays value, using default: " + JSON.stringify(DEFAULTS.workingDays));
            }
        }
    } else {
        logger.log("WARN", MODULE_NAME, "Missing workingDays, using default: " + JSON.stringify(DEFAULTS.workingDays));
    }

    // goTime — validate HH:MM format
    if (raw.goTime !== undefined && raw.goTime !== null && raw.goTime !== "") {
        if (isValidTime(raw.goTime)) {
            config.goTime = raw.goTime;
        } else {
            logger.log("WARN", MODULE_NAME, "Invalid goTime format '" + raw.goTime + "', using default: " + DEFAULTS.goTime);
        }
    } else {
        logger.log("WARN", MODULE_NAME, "Missing goTime, using default: " + DEFAULTS.goTime);
    }

    // returnTime — validate HH:MM format
    if (raw.returnTime !== undefined && raw.returnTime !== null && raw.returnTime !== "") {
        if (isValidTime(raw.returnTime)) {
            config.returnTime = raw.returnTime;
        } else {
            logger.log("WARN", MODULE_NAME, "Invalid returnTime format '" + raw.returnTime + "', using default: " + DEFAULTS.returnTime);
        }
    } else {
        logger.log("WARN", MODULE_NAME, "Missing returnTime, using default: " + DEFAULTS.returnTime);
    }

    // pickupStop — string, use as-is
    if (raw.pickupStop !== undefined && raw.pickupStop !== null && raw.pickupStop !== "") {
        config.pickupStop = String(raw.pickupStop);
    } else {
        logger.log("WARN", MODULE_NAME, "Missing pickupStop, using default: '" + DEFAULTS.pickupStop + "'");
    }

    // dropoffStop — string, use as-is
    if (raw.dropoffStop !== undefined && raw.dropoffStop !== null && raw.dropoffStop !== "") {
        config.dropoffStop = String(raw.dropoffStop);
    } else {
        logger.log("WARN", MODULE_NAME, "Missing dropoffStop, using default: '" + DEFAULTS.dropoffStop + "'");
    }

    // eveningReminderTime — validate HH:MM format (Story 3-3)
    if (raw.eveningReminderTime !== undefined && raw.eveningReminderTime !== null && raw.eveningReminderTime !== "") {
        if (isValidTime(raw.eveningReminderTime)) {
            config.eveningReminderTime = raw.eveningReminderTime;
        } else {
            logger.log("WARN", MODULE_NAME, "Invalid eveningReminderTime format '" + raw.eveningReminderTime + "', using default: " + DEFAULTS.eveningReminderTime);
        }
    }

    // morningDismissTime — validate HH:MM format (Story 3-3)
    if (raw.morningDismissTime !== undefined && raw.morningDismissTime !== null && raw.morningDismissTime !== "") {
        if (isValidTime(raw.morningDismissTime)) {
            config.morningDismissTime = raw.morningDismissTime;
        } else {
            logger.log("WARN", MODULE_NAME, "Invalid morningDismissTime format '" + raw.morningDismissTime + "', using default: " + DEFAULTS.morningDismissTime);
        }
    }

    // saturdayCheckinTime — validate HH:MM format (Story 3-4)
    if (raw.saturdayCheckinTime !== undefined && raw.saturdayCheckinTime !== null && raw.saturdayCheckinTime !== "") {
        if (isValidTime(raw.saturdayCheckinTime)) {
            config.saturdayCheckinTime = raw.saturdayCheckinTime;
        } else {
            logger.log("WARN", MODULE_NAME, "Invalid saturdayCheckinTime format '" + raw.saturdayCheckinTime + "', using default: " + DEFAULTS.saturdayCheckinTime);
        }
    }

    // saturdayDismissTime — validate HH:MM format (Story 3-4)
    if (raw.saturdayDismissTime !== undefined && raw.saturdayDismissTime !== null && raw.saturdayDismissTime !== "") {
        if (isValidTime(raw.saturdayDismissTime)) {
            config.saturdayDismissTime = raw.saturdayDismissTime;
        } else {
            logger.log("WARN", MODULE_NAME, "Invalid saturdayDismissTime format '" + raw.saturdayDismissTime + "', using default: " + DEFAULTS.saturdayDismissTime);
        }
    }

    // rideCheckEnabled — boolean toggle (Story 4-3)
    if (raw.rideCheckEnabled !== undefined && raw.rideCheckEnabled !== null) {
        config.rideCheckEnabled = raw.rideCheckEnabled === true || raw.rideCheckEnabled === "true";
    }

    return { success: true, data: config };
}

/**
 * Read action from the action file (ubot-action.json).
 * Written by the scheduler (Automate) before invoking the script.
 * @returns {string|null} The action string, or null if unavailable
 */
function readActionFile() {
    try {
        var content = null;

        if (typeof files !== "undefined" && files.exists && files.read) {
            if (!files.exists(ACTION_FILE_PATH)) { return null; }
            content = files.read(ACTION_FILE_PATH);
        } else {
            var fs = require("fs");
            if (!fs.existsSync(ACTION_FILE_PATH)) { return null; }
            content = fs.readFileSync(ACTION_FILE_PATH, "utf8");
        }

        var parsed = JSON.parse(content);
        return (parsed && typeof parsed.action === "string") ? parsed.action : null;
    } catch (e) {
        logger.log("WARN", MODULE_NAME, "Failed to read action file: " + e.message);
        return null;
    }
}

/**
 * Get the current action to execute.
 * Priority: 1) action file (ubot-action.json) — written by Automate
 *           2) engine intent extras — passed via am broadcast
 *           3) global UBOT_ACTION — legacy Tasker support
 * @returns {{ success: boolean, data?: { action: string }, error?: string }}
 */
function getAction() {
    try {
        var action = null;

        // 1. Try action file (primary bridge for Automate)
        action = readActionFile();

        // 2. Try reading from intent extras (Autox.js engine args)
        if (!action && typeof engines !== "undefined" && engines.myEngine) {
            var extras = engines.myEngine().execArgv;
            if (extras && extras.action) {
                action = extras.action;
            }
        }

        // 3. Try reading from global UBOT_ACTION (legacy Tasker support)
        if (!action && typeof global !== "undefined" && global.UBOT_ACTION) {
            action = global.UBOT_ACTION;
        }

        if (!action) {
            return { success: false, error: "No action specified" };
        }

        // Validate action is a string
        if (typeof action !== "string") {
            return { success: false, error: "Action must be a string, got " + typeof action };
        }

        return { success: true, data: { action: action } };
    } catch (e) {
        return { success: false, error: e.message };
    }
}

/**
 * Get the current configuration.
 * Calls loadConfig() internally and returns a deep copy.
 * @returns {{ success: boolean, data?: object, error?: string }}
 */
function getConfig() {
    try {
        var result = loadConfig();
        if (!result.success) {
            return result;
        }
        return { success: true, data: JSON.parse(JSON.stringify(result.data)) };
    } catch (e) {
        return { success: false, error: e.message };
    }
}

/**
 * Set the config file path (for testing purposes).
 * @param {string} path
 */
function setConfigFilePath(path) {
    CONFIG_FILE_PATH = path;
}

/**
 * Set the action file path (for testing purposes).
 * @param {string} path
 */
function setActionFilePath(path) {
    ACTION_FILE_PATH = path;
}

module.exports = {
    getAction: getAction,
    getConfig: getConfig,
    loadConfig: loadConfig,
    DEFAULT_CONFIG: DEFAULT_CONFIG,
    DAY_ABBREVS: DAY_ABBREVS,
    setConfigFilePath: setConfigFilePath,
    setActionFilePath: setActionFilePath
};

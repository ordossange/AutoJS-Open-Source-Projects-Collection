/**
 * state.js — Persistent state management module
 *
 * Reads/writes autojs/state.json for booking status, retry counts,
 * and last booking results. Uses atomic writes to prevent corruption.
 * Only this module should directly access state.json.
 */

var logger = require("./log.js");

var MODULE_NAME = "state";

var DEFAULT_STATE = Object.freeze({
    lastBookingDate: null,
    lastBookingResult: null,
    currentWeek: Object.freeze({}),
    retryState: Object.freeze({
        attemptCount: 0,
        lastAttempt: null,
        failedStep: null
    })
});

var STATE_FILE_PATH = "autojs/state.json";

// --- Dual-environment file I/O abstraction ---

var fileIO = (function () {
    if (typeof files !== "undefined" && files.read && files.write && files.exists) {
        // Auto.js environment
        return {
            read: function (filePath) { return files.read(filePath); },
            write: function (filePath, content) { files.write(filePath, content); },
            exists: function (filePath) { return files.exists(filePath); },
            rename: function (src, dest) {
                var result = files.rename(src, dest);
                if (result === false) { throw new Error("files.rename returned false: " + src + " -> " + dest); }
                return true;
            },
            copy: function (src, dest) { return files.copy(src, dest); },
            remove: function (filePath) { return files.remove(filePath); },
            ensureDir: function (dir) { files.ensureDir(dir + "/"); }
        };
    } else {
        // Node.js environment
        var fs = require("fs");
        return {
            read: function (filePath) { return fs.readFileSync(filePath, "utf8"); },
            write: function (filePath, content) { fs.writeFileSync(filePath, content, "utf8"); },
            exists: function (filePath) { return fs.existsSync(filePath); },
            rename: function (src, dest) { fs.renameSync(src, dest); return true; },
            copy: function (src, dest) { fs.copyFileSync(src, dest); return true; },
            remove: function (filePath) {
                if (fs.existsSync(filePath)) { fs.unlinkSync(filePath); }
            },
            ensureDir: function (dir) {
                if (!fs.existsSync(dir)) { fs.mkdirSync(dir, { recursive: true }); }
            }
        };
    }
})();

// --- Internal helpers ---

/**
 * Return a deep copy of an object via JSON round-trip.
 */
function deepCopy(obj) {
    return JSON.parse(JSON.stringify(obj));
}

/**
 * Deep merge source into target. Nested plain objects are merged recursively;
 * all other values (including arrays) replace entirely.
 */
function deepMerge(target, source) {
    var result = deepCopy(target);
    var keys = Object.keys(source);
    for (var i = 0; i < keys.length; i++) {
        var key = keys[i];
        var srcVal = source[key];
        var tgtVal = result[key];
        if (
            srcVal !== null && typeof srcVal === "object" && !Array.isArray(srcVal) &&
            tgtVal !== null && typeof tgtVal === "object" && !Array.isArray(tgtVal)
        ) {
            result[key] = deepMerge(tgtVal, srcVal);
        } else {
            result[key] = deepCopy(srcVal);
        }
    }
    return result;
}

// Track whether corruption recovery already failed to prevent error-log loops
var corruptionResetFailed = false;

// --- Public API ---

/**
 * Read state from autojs/state.json.
 * Returns deep copy of parsed state, or default state if file missing/corrupt.
 * @returns {object} The current state object (always a deep copy)
 */
function read() {
    try {
        if (!fileIO.exists(STATE_FILE_PATH)) {
            return deepCopy(DEFAULT_STATE);
        }

        var content = fileIO.read(STATE_FILE_PATH);
        var parsed = JSON.parse(content);
        corruptionResetFailed = false;
        return deepCopy(parsed);
    } catch (e) {
        // If we already failed to reset, return default silently to avoid log spam
        if (corruptionResetFailed) {
            return deepCopy(DEFAULT_STATE);
        }

        // Corruption detected — JSON.parse or I/O failure
        logger.log("ERROR", MODULE_NAME, "Corrupted state.json: " + e.message + " — resetting to default");

        // Backup corrupted file
        try {
            fileIO.copy(STATE_FILE_PATH, STATE_FILE_PATH + ".bak");
        } catch (backupErr) {
            logger.log("ERROR", MODULE_NAME, "Failed to backup corrupted state.json: " + backupErr.message);
        }

        // Reset to default using atomic write
        var writeResult = write(deepCopy(DEFAULT_STATE));
        if (!writeResult.success) {
            logger.log("ERROR", MODULE_NAME, "Failed to write default state after corruption: " + writeResult.error);
            corruptionResetFailed = true;
        }

        return deepCopy(DEFAULT_STATE);
    }
}

/**
 * Write state to autojs/state.json atomically (write to tmp, then rename).
 * @param {object} newState - The complete state object to write
 * @returns {{ success: boolean, error?: string }}
 */
function write(newState) {
    var tmpPath = STATE_FILE_PATH + ".tmp";
    try {
        // Ensure parent directory exists
        var dirEnd = STATE_FILE_PATH.lastIndexOf("/");
        if (dirEnd > 0) {
            fileIO.ensureDir(STATE_FILE_PATH.substring(0, dirEnd));
        }

        var json = JSON.stringify(newState, null, 2);
        fileIO.write(tmpPath, json);

        try {
            fileIO.rename(tmpPath, STATE_FILE_PATH);
        } catch (renameErr) {
            // Clean up tmp file on rename failure
            try { fileIO.remove(tmpPath); } catch (cleanupErr) { /* best effort */ }
            return { success: false, error: "Rename failed: " + renameErr.message };
        }

        return { success: true };
    } catch (e) {
        // Clean up tmp file if it was created
        try { fileIO.remove(tmpPath); } catch (cleanupErr) { /* best effort */ }
        return { success: false, error: e.message };
    }
}

/**
 * Update state by deep-merging partial state into current state.
 * @param {object} partialState - Fields to update (deep merged)
 * @returns {{ success: boolean, data?: object, error?: string }}
 */
function update(partialState) {
    try {
        var current = read();
        var merged = deepMerge(current, partialState);
        var writeResult = write(merged);

        if (!writeResult.success) {
            return { success: false, error: writeResult.error };
        }

        return { success: true, data: merged };
    } catch (e) {
        return { success: false, error: e.message };
    }
}

// --- Test helpers ---

function _setStatePath(path) { STATE_FILE_PATH = path; }
function _getFileIO() { return fileIO; }
function _resetCorruptionFlag() { corruptionResetFailed = false; }

module.exports = {
    read: read,
    write: write,
    update: update,
    DEFAULT_STATE: DEFAULT_STATE,
    _setStatePath: _setStatePath,
    _getFileIO: _getFileIO,
    _resetCorruptionFlag: _resetCorruptionFlag
};

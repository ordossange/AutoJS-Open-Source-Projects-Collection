/**
 * log.js — File-based logging with automatic 14-day rotation
 *
 * Logs to daily files: logs/booking-YYYY-MM-DD.log
 * Format: [YYYY-MM-DD HH:MM:SS] [LEVEL] [module] message
 * Rotates (deletes) log files older than 14 days on first write of each new day.
 * Never throws across module boundary — fails silently to console on I/O errors.
 */

var VALID_LEVELS = ["INFO", "WARN", "ERROR"];
var LOG_DIR = "logs";
var LOG_PREFIX = "booking-";
var LOG_SUFFIX = ".log";
var RETENTION_DAYS = 14;

var lastRotationDate = null;

// --- Dual-environment file I/O abstraction ---

var fileIO = (function () {
    if (typeof files !== "undefined" && files.ensureDir && files.append) {
        // Auto.js environment
        return {
            ensureDir: function (dir) { files.ensureDir(dir + "/"); },
            append: function (filePath, text) { files.append(filePath, text); },
            listDir: function (dir) {
                var list = files.listDir(dir);
                return list ? Array.prototype.slice.call(list) : [];
            },
            remove: function (filePath) { files.remove(filePath); },
            exists: function (filePath) { return files.exists(filePath); }
        };
    } else {
        // Node.js environment
        var fs = require("fs");
        var path = require("path");
        return {
            ensureDir: function (dir) {
                if (!fs.existsSync(dir)) {
                    fs.mkdirSync(dir, { recursive: true });
                }
            },
            append: function (filePath, text) {
                fs.appendFileSync(filePath, text, "utf8");
            },
            listDir: function (dir) {
                if (!fs.existsSync(dir)) { return []; }
                return fs.readdirSync(dir);
            },
            remove: function (filePath) {
                if (fs.existsSync(filePath)) {
                    fs.unlinkSync(filePath);
                }
            },
            exists: function (filePath) {
                return fs.existsSync(filePath);
            }
        };
    }
})();

// --- Internal helpers ---

function pad(n) {
    return n < 10 ? "0" + n : "" + n;
}

function formatTimestamp(date) {
    var d = date || new Date();
    return d.getFullYear() + "-" + pad(d.getMonth() + 1) + "-" + pad(d.getDate()) +
        " " + pad(d.getHours()) + ":" + pad(d.getMinutes()) + ":" + pad(d.getSeconds());
}

function getDateString(date) {
    var d = date || new Date();
    return d.getFullYear() + "-" + pad(d.getMonth() + 1) + "-" + pad(d.getDate());
}

function getLogFilePath(date) {
    var sep = (typeof require !== "undefined") ? require("path").sep : "/";
    return LOG_DIR + sep + LOG_PREFIX + getDateString(date) + LOG_SUFFIX;
}

function ensureLogDirectory() {
    fileIO.ensureDir(LOG_DIR);
}

/**
 * Parse date from log filename pattern: booking-YYYY-MM-DD.log
 * Returns Date object or null if filename doesn't match.
 */
function parseDateFromFilename(filename) {
    var match = filename.match(/^booking-(\d{4})-(\d{2})-(\d{2})\.log$/);
    if (!match) { return null; }
    var year = parseInt(match[1], 10);
    var month = parseInt(match[2], 10);
    var day = parseInt(match[3], 10);
    if (month < 1 || month > 12 || day < 1 || day > 31) { return null; }
    return new Date(year, month - 1, day);
}

/**
 * Delete log files older than RETENTION_DAYS.
 * Called on first log write of a new day.
 */
function rotateLogs() {
    try {
        var filenames = fileIO.listDir(LOG_DIR);
        var now = new Date();
        var cutoff = new Date(now.getFullYear(), now.getMonth(), now.getDate() - RETENTION_DAYS);
        var sep = (typeof require !== "undefined") ? require("path").sep : "/";
        var deleted = 0;

        for (var i = 0; i < filenames.length; i++) {
            var fileDate = parseDateFromFilename(filenames[i]);
            if (fileDate && fileDate < cutoff) {
                fileIO.remove(LOG_DIR + sep + filenames[i]);
                deleted++;
            }
        }
        return { success: true, data: { deleted: deleted } };
    } catch (e) {
        // Rotation failure should not crash — log to console as fallback
        console.log("[LOG-ROTATION-ERROR] " + e.message);
        return { success: false, error: e.message };
    }
}

// --- Public API ---

/**
 * Log a message to daily log file.
 * @param {string} level - INFO, WARN, or ERROR
 * @param {string} moduleName - Source module name
 * @param {string} message - Log message
 * @returns {{ success: boolean, data?: object, error?: string }}
 */
function log(level, moduleName, message) {
    try {
        // Handle null/undefined parameters gracefully
        if (level === null || level === undefined) { level = "INFO"; }
        if (moduleName === null || moduleName === undefined) { moduleName = "unknown"; }
        if (message === null || message === undefined) { message = ""; }

        // Coerce to strings
        level = String(level);
        moduleName = String(moduleName);
        message = String(message);

        // Validate level
        if (VALID_LEVELS.indexOf(level) === -1) {
            level = "INFO";
        }

        var now = new Date();
        var line = "[" + formatTimestamp(now) + "] [" + level + "] [" + moduleName + "] " + message;

        // Check if rotation is needed (first write of a new day)
        var today = getDateString(now);
        if (lastRotationDate !== today) {
            lastRotationDate = today;
            rotateLogs();
        }

        // Write to file and console
        console.log(line);
        try {
            ensureLogDirectory();
            var logPath = getLogFilePath(now);
            fileIO.append(logPath, line + "\n");
        } catch (fileErr) {
            // File write failed — console fallback already done above
            return { success: false, error: fileErr.message };
        }

        return { success: true, data: { line: line } };
    } catch (e) {
        // Logging must never crash the automation
        try { console.log("[LOG-ERROR] " + e.message); } catch (ignore) { /* truly silent */ }
        return { success: false, error: e.message };
    }
}

// --- Test helpers (not for production use) ---

function _setLogDir(dir) { LOG_DIR = dir; }
function _resetRotationDate() { lastRotationDate = null; }
function _getFileIO() { return fileIO; }

module.exports = {
    log: log,
    rotateLogs: rotateLogs,
    _setLogDir: _setLogDir,
    _resetRotationDate: _resetRotationDate,
    _getFileIO: _getFileIO
};

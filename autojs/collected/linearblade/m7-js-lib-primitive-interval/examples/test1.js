const INTERVAL_NAME = "heartbeat";
let manager = null;
let output = null;
let statusEl = null;
document.addEventListener('DOMContentLoaded', () => {
    // ────────────────────────────────────────────────
    // Your code here — runs once DOM is fully loaded
    // ────────────────────────────────────────────────

    console.log("DOM is ready! 🚀");

    output = document.getElementById('output');
    statusEl = document.getElementById('current-status');

    if (output) {
	output.textContent += "\nPage content loaded at " + new Date().toLocaleTimeString();
    }

    // ────────────────────────────────────────────────
});

// ────────────────────────────────────────────────
//  Logging & UI helpers
// ────────────────────────────────────────────────
function log(text, className = 'info') {
    const line = document.createElement('div');
    line.className = `log-line ${className}`;
    line.textContent = `[${new Date().toLocaleTimeString()}] ${text}`;
    output.appendChild(line);
    output.scrollTop = output.scrollHeight;
    console.log(text);
    updateStatus();
}

function clearOutput() {
    output.innerHTML = '';
    log('Output cleared', 'warn');
}

function updateStatus() {
    if (!manager) {
        statusEl.textContent = 'manager not created';
        statusEl.style.color = '#888';
        return;
    }
    if (!manager.has(INTERVAL_NAME)) {
        statusEl.textContent = 'heartbeat not registered';
        statusEl.style.color = '#888';
        return;
    }
    const iv = manager.get(INTERVAL_NAME);
    statusEl.textContent = iv.status.toUpperCase();
    if (iv.status === 'running')    statusEl.style.color = '#0d8';
    if (iv.status === 'paused')     statusEl.style.color = '#ff8';
    if (iv.status === 'cancelled')  statusEl.style.color = '#f66';
}

// ────────────────────────────────────────────────
//  Core functions
// ────────────────────────────────────────────────
function ensureManager() {
    if (manager) return true;
    if (!window.lib?.interval) {
        log("ERROR: window.lib.interval not found", "error");
        return false;
    }
    const { manager: IntervalManager } = window.lib.interval;
    manager = new IntervalManager({
        autoRemove: true,
        pauseWhenHidden: true,
        pauseWhenOffline: true,
    });
    log("IntervalManager created", "info");
    return true;
}


function registerHeartbeat() {
    if (!ensureManager()) return;

    if (manager.has(INTERVAL_NAME)) {
        log(`"${INTERVAL_NAME}" already registered`, "warn");
        return;
    }

    manager.register({
        name: INTERVAL_NAME,
        everyMs: 1800,
        maxRuns: 8,                    // will trigger onDestroy via 'maxRuns'
        priority: "low",
        overlapPolicy: "coalesce",
        errorPolicy: "continue",
        runWhenHidden: false,
        runWhenOffline: false,
        workspace: { lastBeat: null },

        // NEW: Lifecycle hooks for demo
        onConstruct: (ctx) => {
            log(`[CONSTRUCT] ${ctx.name} initialized at ${new Date(ctx.now).toLocaleTimeString()}`, "info");
            ctx.workspace.phase = "ready";
            ctx.workspace.initTime = ctx.now;
            // You could open connections, load data, etc. here
        },

        fn: (ctx) => {
            const { runs, name, now } = ctx;
            log(`[${name}] beat #${runs} (execution ${runs + 1} of maxRuns)`, "info");
        },

        onDestroy: (ctx, reason) => {
            const duration = ctx.now - (ctx.workspace.initTime || ctx.now);
            log(`[DESTROY] ${ctx.name} terminated (reason: ${reason}) after ~${Math.round(duration/1000)} seconds`, "warn");
            log(`Final workspace: ${JSON.stringify(ctx.workspace, null, 2)}`, "warn");
            // You could close connections, save stats, notify UI, etc. here
        }
    });

    log(`Registered interval: ${INTERVAL_NAME} (with lifecycle hooks)`, "info");
}

function listIntervals() {
    if (!ensureManager()) return;
    const names = manager.list();
    if (names.length === 0) {
        log("No intervals registered", "warn");
        return;
    }

    log(`Registered intervals (${names.length}):`, "list");
    names.forEach(name => {
        const iv = manager.get(name);
        const snap = iv.snapshot();
        log(
            `  • ${name.padEnd(20)} | status: ${snap.status.padEnd(10)} | runs: ${snap.runs} | next: ${snap.nextRunAt ? new Date(snap.nextRunAt).toLocaleTimeString() : '—'}`,
            "list"
        );
    });
}

// ────────────────────────────────────────────────
//  Action buttons (delegating to manager)
// ────────────────────────────────────────────────
function startHeartbeat()    { if (ensureManager()) { manager.start(INTERVAL_NAME);    log("Started", "info"); } }
function pauseHeartbeat()     { if (ensureManager()) { manager.pause(INTERVAL_NAME);    log("Paused", "warn"); } }
function resumeHeartbeat()    { if (ensureManager()) { manager.start(INTERVAL_NAME);    log("Resumed", "info"); } }
function runNowHeartbeat()    { if (ensureManager()) { manager.runNow(INTERVAL_NAME);   log("Run Now triggered", "info"); } }
function stepHeartbeat()      { if (ensureManager()) { manager.step(INTERVAL_NAME);     log("Stepped once → paused", "info"); } }
function resetCounters()      { if (ensureManager()) { manager.signal(INTERVAL_NAME, "reset"); log("Counters reset", "info"); } }
function cancelHeartbeat()    { if (ensureManager()) { manager.cancel(INTERVAL_NAME);   log("Cancelled / Removed", "danger"); } }

// Initial status check
window.addEventListener('load', updateStatus);

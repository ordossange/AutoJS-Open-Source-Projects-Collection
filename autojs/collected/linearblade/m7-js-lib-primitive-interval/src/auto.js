/*
 * Copyright (c) 2025 m7.org
 * License: MTL-10 (see LICENSE.md)
 */

// auto.js
//
// Backward-compatible shim for legacy m7 usage.
// - v098 style: if global lib exists, auto-install into it.
// - v1 style: no global lib required; this file safely no-ops.
//
// For explicit/module installs, prefer importing install() directly.

import install, { IntervalManager, ManagedInterval } from './install.js';

const MOD = '[primitive.interval]';

const host = resolveHost();
const lib = (host && host.lib) ? host.lib : null;

let installResult = null;

if (lib) {
    installResult = install(lib, {});
} else if (host && host.console && typeof host.console.warn === 'function') {
    host.console.warn(`${MOD} auto.js: global lib not found; skipping auto-install.`);
}

const interval =
    installResult && installResult.namespace
        ? installResult.namespace
        : {
            Manager: IntervalManager,
            Interval: ManagedInterval,
            IntervalManager,
            ManagedInterval,
        };

const intervalManager =
    installResult && Object.prototype.hasOwnProperty.call(installResult, 'instance')
        ? installResult.instance
        : null;

export { interval, intervalManager, IntervalManager, ManagedInterval, install };
export default interval;

function resolveHost() {
    if (typeof globalThis !== 'undefined') return globalThis;
    if (typeof window !== 'undefined') return window;
    if (typeof global !== 'undefined') return global;
    return undefined;
}

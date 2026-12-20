#!/usr/bin/env node
"use strict";
var __importStar = (this && this.__importStar) || function (mod) {
    if (mod && mod.__esModule) return mod;
    var result = {};
    if (mod != null) for (var k in mod) if (Object.hasOwnProperty.call(mod, k)) result[k] = mod[k];
    result["default"] = mod;
    return result;
};
Object.defineProperty(exports, "__esModule", { value: true });
const child_process_1 = require("child_process");
const yargs = __importStar(require("yargs"));
const fs_1 = require("fs");
const { readFile, writeFile } = fs_1.promises;
async function start(exec, argv, pidfile) {
    const cp = child_process_1.spawn(exec, argv, {
        stdio: 'ignore',
        detached: true,
    });
    await writeFile(pidfile, String(cp.pid), 'utf-8');
    cp.unref();
    process.exit(0);
}
async function main({ _: [cmd, ...args], pidfile, logs }) {
    switch (cmd) {
        case 'start': {
            const [exec, ...argv] = args;
            console.log(`runngin ${exec} with args ${argv}`);
            console.log(`pidfile: ${pidfile}`);
            console.log(`logs: ${logs}`);
            return start(exec, argv, pidfile);
        }
        default:
            console.error(`usage: start --pidfile FILE --logs FILE COMMAND ARGS...`);
    }
}
main(yargs.argv);

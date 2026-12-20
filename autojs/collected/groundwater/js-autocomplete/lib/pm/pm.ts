#!/usr/bin/env node
import { spawn } from 'child_process'
import * as yargs from 'yargs'
import { promises, createWriteStream } from 'fs'
const { readFile, writeFile } = promises

async function start(exec, argv, pidfile) {
    const cp = spawn(exec, argv, {
        stdio: 'ignore',
        detached: true,
    })
    await writeFile(pidfile, String(cp.pid), 'utf-8')
    cp.unref()
    process.exit(0)
}
async function main({ _: [cmd, ...args], pidfile, logs }) {
    switch (cmd) {
        case 'start': {
            const [exec, ...argv] = args
            console.log(`runngin ${exec} with args ${argv}`)
            console.log(`pidfile: ${pidfile}`)
            console.log(`logs: ${logs}`)

            return start(exec, argv, pidfile)
        }
        default:
            console.error(`usage: start --pidfile FILE --logs FILE COMMAND ARGS...`)
    }
}
main(yargs.argv as any)

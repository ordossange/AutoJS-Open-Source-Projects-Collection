#!/usr/bin/env node

import fs from 'fs'
import net from 'net'
import yargs from 'yargs'
import {spawn} from 'child_process'

import {gh_tar} from './gh.tar'
import {gh_file} from './gh.file'
import {gh_repos} from './gh.repos'
import {gh_test} from './gh.test'
import {gh_user} from './gh.user'

const {promises:{open}} = fs

async function main({pipe, C, _}) {
    let {fd} = await open(pipe, fs.constants.O_RDONLY | fs.constants.O_NONBLOCK)
    let p = new net.Socket({fd})

    let [cmd, ...args] = _
    let cp = spawn(cmd, args, {stdio: 'inherit'})

    cp.on('exit', (code: number) => {
        process.exit(code)
    })

    for await(let line of p) {
        let [command, ...target] = line.toString('utf-8').trim().split(/\s+/)
        process.stdout.write(`${command}: ${target.join(' ')}` , 'utf-8')

        switch(command) {
        case 'repo': {
            await gh_repos({C, _: target})
            break
        }
        case 'package': {
            break
        }
        case 'encode': {
            await gh
            break
        }
        case 'tarball': {
            break
        }
        }
    }
}

main(
    yargs
    .option('pipe', {type: 'string'})
    .demandOption(['pipe', 'C'])
    .help()
    .argv
)

#!/usr/bin/env node

import fs from 'fs'
import net from 'net'
import yargs from 'yargs'
import {spawn} from 'child_process'

import { TokenizerToDB } from './tokenize.db'
import { dirname } from 'path';
import { Client } from 'pg'

const {promises:{open, writeFile}} = fs

let done = () => {}
let client = new Client()
let tdb = new TokenizerToDB(client)
let connect: any = async () => {
    await client.connect()
    connect = () => {}
    done = () => client.end()
}

async function start({pipe, C, _}) {
    let {fd} = await open(pipe, fs.constants.O_RDONLY | fs.constants.O_NONBLOCK)
    let p = new net.Socket({fd})

    let [cmd, ...args] = _
    
    let cp 
    let d
    let exit: Promise<IteratorResult<any>> = new Promise(done => {
        d = done
    })

    if (cmd) {
        console.log(`spawning ${cmd}`)
        cp = spawn(cmd, args, {stdio: 'inherit'})
        cp.on('exit', code => {
            d({value: code, done: true})
        })
    } else {
        console.log(`no child process`)
    }

    async function * gen() {
        let tail = ''
        let it = p[Symbol.asyncIterator]()
        while(true) {
            let {value, done} = await Promise.race([exit, it.next()])
            if (done) {
                return
            }
            else {
                let head = (tail + value.toString('utf-8')).split('\n')
                tail = head.pop() || ''
                yield * head
            }
        }
    }

    for await(let line of gen()) {
        await connect()

        let [command, ...target] = line.trim().split(/\s+/)
        let file = dirname(target.join(' '))

        console.log(`${command}: ${file}`)

        switch(command) {
        case 'tokenize': {
            try {
                await tdb.read_file(file)
                await writeFile(file + '/.tokenized', '')
            } catch (e) {
                console.error(e)
            }
            break
        }
        }
    }

    await done()
    process.exit()
}

start(
    yargs
    .option('pipe', {type: 'string'})
    .demandOption(['pipe', 'C'])
    .help()
    .argv
)

#!/usr/bin/env node

import * as yargs from 'yargs'
import { promises } from 'fs'

const { readFile } = promises

process.on('unhandledRejection', err => {
    throw err
})

import { Client } from 'pg'
import { createWriteStream } from 'fs'

async function main({ out, N, encoding }) {
    let client = new Client()
    await client.connect()

    function* files() {
        for (let i = 0; i < N; i++) yield i
    }

    const enc_: { [s: number]: string } = JSON.parse(await readFile(encoding, 'utf-8'))
    const enc = new Map()

    for (let [key, val] of Object.entries(enc_)) {
        enc.set(val, +key)
    }

    // const rev = {}
    // for (let [key, val] of Object.entries(enc)) {
    //     rev[val] = +key
    // }

    let out_file = createWriteStream(out)
    for (let i of files()) {
        let { rows } = await client.query(`SELECT point.token, value from point JOIN token ON point.token = token.id WHERE file = $1 ORDER BY position ASC;`, [i])
        // let text = rows.map(row => row.value).join('')

        let tensor;
        tensor = rows.map(row => row.value)
        tensor = [
            enc.get('/* start */'),
            ...tensor.map(val => (enc.get(val) || enc.get('/* unknown */'))),
            enc.get('/* end */')
        ]

        await out_file.write(JSON.stringify(tensor) + '\n')

        process.stdout.write(`\r${i}      `)
    }
    console.log()

    // await writer.close()
    return client.end()
}

main(yargs
    .option('encoding')
    .option('out')
    .option('N')
    .demandOption(['out', 'N', 'encoding'])
    .argv)


import * as yargs from 'yargs'
import { promises } from 'fs'

const { readFile } = promises

process.on('unhandledRejection', err => {
    throw err
})

async function main({ jsons, encoding, take, skip }) {
    let lines = (await readFile(jsons, 'utf-8')).split('\n')
    let enc = JSON.parse(await readFile(encoding, 'utf-8'))
    let out = JSON.parse(lines[skip]).map(l => enc[l])

    console.log(out.join(''))
}

main(yargs
    .option('jsons')
    .option('encoding')
    .option('take')
    .option('skip')
    .demandOption(['take', 'skip', 'encoding', 'jsons'])
    .argv)


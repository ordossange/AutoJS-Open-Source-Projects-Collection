#!/usr/bin/env node
const yargs = require('yargs')
const { Client } = require('pg')

const es = require('esprima')
const fs = require('fs').promises

function trytemplate(v) {
    if (v[0] === '`' && v.slice(v.length - 2) === '${') {
        return '`...${'
    }
    if (v[0] === '`' && v[v.length - 1] === '`') {
        return '`...`'
    }
    if (v[0] === '}' && v[v.length - 1] === '`') {
        return '}...`'
    }
    if (v[0] === '}' && v.slice(v.length - 2) === '${') {
        return '}...${'
    }
}

async function* newlines(iter) {
    var buff = ''
    var flush = []
    for await (let i of iter) {
        var [head, ...tail] = i.toString('utf-8').split('\n')
        head = buff + head
        buff = tail.pop()
        yield* [...flush, head, ...tail]
        flush = []
    }
}

class Counter {
    constructor() {
        this.$ = new Map()
    }
    static async NewFromSql(pg, type) {
        return new Counter(pg, type)
    }
    count({ type, value }) {
        if (!this.$.has(type)) this.$.set(type, new Map())
        if (!this.$.get(type).has(value)) this.$.get(type).set(value, 0)

        this.$.get(type).set(value, this.$.get(type).get(value) + 1)
    }
    *[Symbol.iterator]() {
        for (let type of this.$.keys()) {
            for (let value of this.$.get(type).keys()) {
                if (value.indexOf('\u0000') > -1) continue
                yield [value, type, this.$.get(type).get(value)]
            }
        }
        this.$ = new Map()
    }
}

class Store {
    constructor(cli) {
        this.cli = cli
    }
    async save(iter) {
        var data = Array.from(iter)

        // take top 50 entries
        // data = data.sort((a, b) => b[2] - a[2]).slice(0, limit)

        if (data.length === 0) return
        try {
            for (let d of data) {
                await this.cli.query(`INSERT INTO token (name, type, count) VALUES ($1,$2,$3)`, d)
            }
        } catch (e) {
            throw e
        }
    }
}

function wait(n) {
    let done
    let p = new Promise(d => done = d)
    setTimeout(done, n)
    return p
}

async function main(argv) {
    const counter = new Counter()
    console.error(`Connecting...`)
    const client = new Client()
    await client.connect()
    const store = new Store(client)

    let z = 0
    for await (let filepath of newlines(process.stdin)) {
        var data = await fs.readFile(filepath, 'utf-8')

        const size = data.split('\n').length
        if (size > 5e3) {
            console.error(`Skipping ${filepath} with size ${size}`)
            continue
        }

        try {
            // the shebang will not tokenize, since it's not valid js
            if (data[0] === '#') {
                data = '//' + data
            }
            const tokens = es.tokenize(data)
            tokens.forEach(token => counter.count(token))

            console.log(`[${
                String(z).padStart(8, '0')
                }] Tokenized ${
                String(tokens.length).padStart(8, ' ')
                } tokens from ${
                filepath
                }`)
        } catch (e) {
            console.error(`Package ${filepath}: Error: ${e.message}`)
            console.error(e)
        }

        z++

        if (z % 5000 === 0) {
            await Promise.all([
                store.save(counter),
                wait(5 * 1000),
            ])
        }
    }
    await store.save(counter)
    await client.end()
}

main(yargs
    .argv)
    .catch(e => {
        console.error(e)
        process.exit(1)
    })
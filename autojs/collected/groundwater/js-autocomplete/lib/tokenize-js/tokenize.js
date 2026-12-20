#!/usr/bin/env node
const yargs = require('yargs')
const { Client } = require('pg')

const es = require('esprima')
const fs = require('fs').promises
const TGZ = require('./tar.js')

const TokenIndex = [
    'EMPTY', // 0
    'START', // 1
    'UNKNOWN',
    '=',
    '.',
    ';',
    '-',
    '+',
    '*',
    '/',
    '(',
    ')',
    '^',
    '{',
    '}',
    '[',
    ']',
    '!',
    '?',
    '&',
    '|',
    '"',
    '\'',
    ',',
    '%',
    '`',
    '>',
    '<',
    '\\',
    '==',
    '!=',
    '>=',
    '<=',
    '++',
    '--',
    '+=',
    '-=',
    '&&',
    '||',
    '!==',
    '===',
    ':',
    'var',
    'let',
    'const',
    'for',
    'function',
    'class',
    'case',
    'break',
    'catch',
    'try',
    'continue',
    'null',
    'undefined',
    'return',
    'this',
    'throw',
    'true',
    'false',
    'new',
    'if',
    'do',
    'in',
    'with',
    'default',
    'finally',
    'typeof',
    'instanceof',
    'switch',
    'else',
    'while',
    'RegExp',
    'Number',
    'String',
    'Identifier',
    'delete',
    '=>',
    'NaN',
    'extends',
    '~',
    '`--${',
    '`${',
    '}\'.`',
    '}.`',
    '}/`',
    '}`',
    'export',
    '>>=',
    '<<',
    '>>',
    '...',
    'super',
    'void',
    '&=',
    '|=',
    '<<=',
    '<<<',
    '>>>',
    '%=',
    '^=',
    '>>>=',
    '*=',
    '/=',
    'import',
    'debugger',
    'yield',
    'enum',
    '0',
    '1',
    '-1',
    'TEMPLATE_LEFT',
    'TEMPLATE_RIGHT',
    'TEMPLATE_STRING',
    'TEMPLATE_MIDDLE',
    'EOF',
]
const VARIALBES = []
for (let i = 0; i < 1000; i++) {
    VARIALBES.push(`var${String(i).padStart(3, '0')}`)
}

const TokenIndexLimit = 199
const Keyword = TokenIndex.reduce((obj, key) => {
    obj[key] = TokenIndex.indexOf(key)
    return obj
}, {})

function abort(value, type) {
    throw new Error(`${type}: ${value}`)
}
function trytemplate(v) {
    if (v[0] === '`' && v.slice(v.length - 2) === '${') {
        return Keyword.TEMPLATE_LEFT
    }
    if (v[0] === '`' && v[v.length - 1] === '`') {
        return Keyword.TEMPLATE_STRING
    }
    if (v[0] === '}' && v[v.length - 1] === '`') {
        return Keyword.TEMPLATE_RIGHT
    }
    if (v[0] === '}' && v.slice(v.length - 2) === '${') {
        return Keyword.TEMPLATE_MIDDLE
    }
}
class IdTracker {
    constructor(limit = 1000) {
        this.map = new Map()
        this.limit = limit
        this.count = 0
    }
    id(name) {
        const id = this.map.get(name)
        if (id) {
            return id
        } else {
            if (this.count >= this.limit) {
                throw new Error(`E_LIMIT_IDS`)
            } else {
                const newId = `var${String(this.count++).padStart(3, '0')}`
                this.map.set(name, newId)
                return newId
            }
        }
    }
    static New() {
        return new IdTracker()
    }
}
class Encoder {
    constructor(
        ids,
        map
    ) {
        this.ids = ids
        this.map = map
    }
    vectorize({ type, value }) {
        switch (type) {
            case 'Keyword': return this.map.get(value) || abort(value, type)
            case 'Punctuator': return this.map.get(value) || abort(value, type)
            case 'Null': return this.map.get(value) || abort(value, type)
            case 'Boolean': return this.map.get(value) || abort(value, type)
            case 'String': {
                return this.map.get(value) || this.map.get('String')
            }
            case 'RegularExpression': return this.map.get('RegExp')
            case 'Numeric': {
                return this.map.get(String(value)) || this.map.get('Number')
            }
            case 'Identifier': {
                if (!isNaN(Number(this.map.get(value)))) {
                    return this.map.get(value)
                }
                let out = this.ids.id(value)
                return this.map.get(out)
            }
            case 'Template': return trytemplate(value) || abort(value, type)
            default:
                throw new Error(`Unknown type ${type} with value ${value}`)
        }
    }
    toJSON() {
        const out = {}
        for (let key of this.map.keys()) {
            out[key] = this.map.get(key)
        }
        return out
    }
    static FromJSON(obj) {
    }
}
async function try_save(file, data) {
    return fs.writeFile(file, JSON.stringify(data))
}


async function print_encodings(files) {
    const map = new Map()

    const lists = await Promise.all(
        files.map(async (file) => JSON.parse(await fs.readFile(file, 'utf-8')))
    )
    var i = 0
    for (let obj of [TokenIndex, VARIALBES, ...lists]) {
        for (let key of obj) {
            if (map.has(key)) continue
            map.set(key, i)
            i++
        }
    }

    const encoder = new Encoder(new IdTracker(), map)
    process.stdout.write(JSON.stringify(encoder, null, 2))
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
    constructor(client, limit = 25) {
        this.$ = {}
        this.client = client
        this.limit = limit
    }
    static async NewFromSql(pg, type) {
        return new Counter(pg, type)
    }
    count(key) {
        if (this.$[key]) {
            this.$[key]++
        } else {
            this.$[key] = 1
        }
    }
    countString(str) {
        const s = str.substr(1, str.length - 2)
        this.count("'" + s + "'")
    }
    countIdentifier(t) {
        this.count(t)
    }
    async save(type) {
        var data = []
        for (let key of Object.keys(this.$)) {
            data.push([key, type, this.$[key] || 0])
        }

        // take top 50 entries
        data = data.sort((a, b) => b[2] - a[2]).slice(0, 50)

        if (data.length === 0) return
        try {
            for (let d of data) {
                await this.client.query(`INSERT INTO token (name, type, count) VALUES ($1,$2,$3)`, d)
            }
        } catch (e) {
            console.error(query)
            throw e
        }
        this.$ = {}
    }
}
Counter.FakeCounter = {
    countString() { },
    countIdentifier() { },
    save() { },
}

class Counters {
    constructor(strings, tokens, other, maxSize = 20) {
        this.strings = strings
        this.tokens = tokens
        this.other = other
        this.maxSize = maxSize
    }
    async countTokens(tokens) {
        for (let next of tokens) {
            if (next.value.length > this.maxSize) continue
            switch (next.type) {
                case 'String': {
                    this.strings.countString(next.value)
                    break
                }
                case 'Identifier': {
                    this.tokens.countIdentifier(next.value)
                    break
                }
            }
        }
        await this.strings.save('string')
        await this.tokens.save('token')
    }
}

async function tokenize_files({ counter, archive, files }) {
    console.error(`Connecting...`)

    const tgz = new TGZ()
    const map = new Map()

    const lists = await Promise.all(
        files.map(async (file) => JSON.parse(await fs.readFile(file, 'utf-8')))
    )
    for (let obj of [TokenIndex, VARIALBES, ...lists]) {
        for (let key of Object.keys(obj)) {
            if (map.has(key)) continue
            map.set(key, obj[key])
        }
    }
    console.error(`Map length: ${map.size}`)

    var z = 0
    for await (let pkg of newlines(process.stdin)) {
        // console.error(file)
        var i = 0
        var j = 0

        var data = await fs.readFile(pkg, 'utf-8')
        const path = pkg

        // for await (let [data, path, { size }] of tgz.read(pkg)) {
        const size = data.split('\n').length
        if (size > 5e3) {
            console.error(`Skipping ${pkg} :: ${path} with size ${size}`)
            continue
        }

        i++
        const encoder = new Encoder(new IdTracker(), map)
        try {

            // the shebang will not tokenize, since it's not valid js
            if (data[0] === '#') {
                data = '//' + data
            }

            const tokens = es.tokenize(data)

            if (archive) {
                const vector = ['START', ...tokens, 'EOF'].map(token => encoder.vectorize(token))
                await archive.addFileAsVector(pkg, path, vector)
            }

            // if (counter) {
            await counter.countTokens(tokens)
            // await counter.commit()
            // }

            j += tokens.length

        } catch (e) {
            console.error(`Package ${pkg}/${path}: Error: ${e.message}`)
            console.error(e)
        }
        console.log(`[${
            String(z++).padStart(8, '0')
            }] Tokenized ${
            String(i).padStart(4, ' ')
            } files and ${
            String(j).padStart(8, ' ')
            } tokens from ${
            pkg
            }`)
    }
    console.log('END')
}

class Archive {
    constructor(client) {
        this.client = client
    }
    async addFileAsVector(pkg, name, vec) {
        const { client } = this
        try {
            await client.query(`INSERT INTO file (package, name, length, body) VALUES ($1,$2,$3,$4)`, [
                pkg,
                name,
                vec.length,
                vec
            ])
        } catch (e) {
            console.error(pkg,
                name,
                vec.length,
                vec)
            throw e
        }
    }
}

async function main(argv) {
    const { count, encode } = argv
    const [cmd, ...args] = argv._
    switch (cmd) {
        case 'encodings': return print_encodings(args)
        case 'tokenize': {
            const files = args
            const { count = null, encode = null } = argv
            const client = new Client()
            await client.connect()
            const counter = (function (count) {
                if (count) {
                    return new Counters(new Counter(client), new Counter(client))
                } else {
                    return {
                        countTokens() { }
                    }
                }
            }(count))
            const archive = (function (encode) {
                if (encode) {
                    return new Archive(client)
                } else {
                    return null
                }
            }(encode))
            await tokenize_files({ counter, archive, files }, args)
            return process.exit(0)
        }
        default:
            throw new Error(`usage: $0 COMMAND [OPTIONS] [...ARGS]

COMMANDS

    encodings   print encodings as JSON to stdout
    tokenize    print tokenize ARGS as JSON to stdout
    strings     print histogram of strings
`)
    }
}

main(yargs
    .boolean('count')
    .boolean('encode')
    .argv)

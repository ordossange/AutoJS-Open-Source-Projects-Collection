#!/usr/bin/env node

import yargs from 'yargs'
import {Token, Tokenizer} from './src/tokenizer'
import {TGZ} from './src/tar'
import fs from 'fs'
import { join } from 'path'
import {Client} from 'pg'

const {promises: {readFile}} = fs

const {
} = process.env

function get_or_set(map, key) {
    if (!map.has(key)) {
        map.set(key, new Map())
    }
    return map.get(key)
}

class NDMap<T, Z extends Array<any>> {
    public static NewWithDimension<T, Z extends Array<any>>(n) {
        return new NDMap<T, Z>(n)
    }
    private map = new Map()
    private constructor(
        public dim = 2
    ) {}
    get(...keys: Z): T {
        if (keys.length !== this.dim) {
            throw new Error(`Got ${keys.length} keys for dimension ${this.dim}`)
        }
        let last = keys.pop()
        let map = this.map
        for(let key of keys) {
            map = get_or_set(map, key)
        }
        return map.get(last)
    }
    has(...keys: Z): boolean {
        if (keys.length !== this.dim) {
            throw new Error(`Got ${keys.length} keys for dimension ${this.dim}`)
        }
        let last = keys.pop()
        let map = this.map
        for(let key of keys) {
            map = get_or_set(map, key)
        }
        return map.has(last)
    }
    set(val: T, ...keys: Z) {
        if (keys.length !== this.dim) {
            throw new Error(`Got ${keys.length} keys for dimension ${this.dim}`)
        }
        let last = keys.pop()
        let map = this.map
        for(let key of keys) {
            map = get_or_set(map, key)
        }
        return map.set(last, val)
    }
}

type CodePoint = {row:number, col: number, point: number}
type EncoderOpts = {
    pkg: string,
    path: string,
    deps: string[]
    language: string,
}
class Encoder {
    private token_cache = NDMap.NewWithDimension<CodePoint, [string, string]>(2)
    private constructor(
        public client: Client
    ) {}
    public static async Singleton(client) {
        return new Encoder(client)
    }
    async encode({pkg, deps, path, language}: EncoderOpts, tokens: IterableIterator<Token>) {
        let out: CodePoint[] = []
        let trim_size = 1024
        function* trim(tokens: IterableIterator<Token>): IterableIterator<Token> {
            for(let {type, value, row, col} of tokens) {
                if (value.length > trim_size) {
                    value = value.substr(0, trim_size)
                }
                yield {type, value, row, col, trimmed: true}
            }
        }
        
        console.log(`inserting package ${pkg}`)
        let {rows:[{id: pkgid}]} = await this.client.query(`
            WITH ins AS (
                INSERT INTO package (namespace, name)
                VALUES ($1, $2)
                ON CONFLICT (namespace, name) DO NOTHING
                RETURNING *
            )
            SELECT * FROM ins
            UNION
            SELECT * FROM package
                WHERE namespace = $1 and name = $2;
        `, [
            'github',
            pkg
        ])
        console.log(`package ${pkg} has id ${pkgid}`)
        
        for(let dep in deps) {
            console.log(`inserting dep ${dep}`)
            await this.client.query(`
                WITH dep AS (
                    INSERT INTO package (namespace, name)
                    VALUES ($1, $3)
                    ON CONFLICT (namespace, name) DO NOTHING
                    RETURNING *
                )
                INSERT INTO dependency (source, depends) 
                SELECT CAST($2 AS INTEGER), id FROM dep 
                UNION
                SELECT CAST($2 AS INTEGER), id FROM package WHERE name = $3 and namespace = $1
                ON CONFLICT (source, depends) DO NOTHING;
            `, [
                'github',
                pkgid,
                dep,
            ])
        }

        for(let {type, value, row, col, trimmed} of trim(tokens)) {
            if (!this.token_cache.has(type, value)) {
                let q = `
                WITH ins AS (
                    INSERT INTO token (type, value, trimmed)
                    VALUES ($1, $2, $3)
                    ON CONFLICT (type, value) DO NOTHING
                    RETURNING *
                )
                SELECT * FROM ins
                UNION
                SELECT * FROM token
                    WHERE type = $1 and value = $2;
                `
                let res = await this.client.query(q, [type, value, trimmed])
                let {rows:[{id}]} = res
                this.token_cache.set({point: id, row, col}, type, value)
            }
            out.push(this.token_cache.get(type, value))
        }
        let length = out.length
        let {rows: [{id}]} = await this.client.query(`
        WITH ins AS (
            INSERT INTO file (path, language, length)
            VALUES ($1, $2, $3)
            ON CONFLICT (path) DO NOTHING
            RETURNING *
        )
        SELECT * FROM ins
        UNION
        SELECT * FROM file
            WHERE path = $1;
        `, [
            path,
            language,
            length
        ])
        for (let i=0; i<out.length; i++) {
            let {point, row, col} = out[i]
            await this.client.query(`
            WITH ins AS (
                INSERT INTO point (file, token, row, col, position)
                VALUES ($1, $2, $3, $4, $5)
                ON CONFLICT (file, position) DO NOTHING
                RETURNING *
            )
            SELECT * FROM ins
            UNION
            SELECT * FROM point
                WHERE file = $1 and position = $5
            `, [
                id,
                point, 
                row,
                col,
                i,
            ])
        }
        return out
    }
}

// export async function tokenize({_: files, client:cli}) {
//     client = cli
//     for(let file of files) {
//         try {
//             await read_file(file)
//         } catch(e) {
//             console.log(`Cannot tokenize ${file}`)
//         }
//     }
// }

export class TokenizerToDB {
    constructor(public client: Client){}
    async read_file(file) {
        let z = new TGZ()
        let c = await Encoder.Singleton(this.client)
        let t = Tokenizer.New()

        let packagejson = JSON.parse(await readFile(join(file, 'package.json'), 'utf-8'))
        let deps = packagejson.dependencies

        let filter = (path, entry) => {
            const isJS = path.substr(path.length - 3, path.length) === '.js'
            const isSmall = entry.header.size < 1024 * 500
            const is_node_modules = path.indexOf('node_modules') > -1
            const is_bower_component = path.indexOf('components') > -1
            const is_vendored = path.indexOf('vendor') > -1
            const is_jquery = path.indexOf('jquery') > -1
            const is_spec = path.indexOf('spec') > -1
            const is_test = path.indexOf('test') > -1
            const is_demo = path.indexOf('demo') > -1

            const keep = isJS && isSmall && !is_node_modules && !is_bower_component && !is_vendored && !is_jquery && !is_spec && !is_test && !is_demo

            if (isJS && !keep) {
                console.error(`Skipping ${path}`)
            }

            return keep
        }
        all: for await(let {data, path, header} of z.read(join(file, 'master.tar.gz'), filter)) {
            let scn = (data.match(/\;/g)||[]).length
            let nln = (data.match(/\n/g)||[]).length
            let s2n_ratio = scn/nln
            if (
                s2n_ratio > 1 ||
                data.substr(0, 9)=== '(function'
            ) {
                console.error(`skipping possibly transpiled source ${path}`)
            } else {
                try {
                    let language = 'javascript'
                    let pkg = file.split('/').slice(-2).join('/')
                    let out = await c.encode({pkg, deps, path, language}, t.tokenize(data))
                    console.log(`${file} :: ${path} :: tokenized ${out.length} tokens`)
                }catch(e) {
                    console.error(data)
                    console.error(file, path)
                    throw e
                }
            }
        }
    }
}

// if (require.main === module) {
//     tokenize(
//         yargs
//         .help()
//         .argv
//     )
// }

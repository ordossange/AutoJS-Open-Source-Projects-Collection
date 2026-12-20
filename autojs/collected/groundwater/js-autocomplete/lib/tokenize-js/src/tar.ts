import { ReadStream, createReadStream } from "fs";

const tar = require('tar')
const s2p = require('stream-to-promise')
// const s2i = require('stream-to-async-iterator')

type TGZReadStream = ReadStream & {header: {[s:string]:any}}

export class TGZ {
    max_bytes = 1024 * 4
    async *next(arg): AsyncIterableIterator<string> {
        const entries: any = []
        var cont = () => { }
        var wait = new Promise(done => cont = done)
        await tar.t({
            file: arg,
            onentry(entry) {
                entries.push(entry)
            },
            filter(path) {
                return path.slice(path.length - 3) === '.js'
            }
        })
        yield* entries.map(x => x.path)
    }
    async *read(arg, filter) {
        var c = () => { }
        var p = new Promise(d => c = d)
        var done = false
        var e: TGZReadStream[] = []
        const t = new tar.Parse({
            filter
        })
        t.on('error', e => {
            console.error(e)
        })
        t.on('entry', entry => {
            e.push(entry)
            c()
        })
        createReadStream(arg).pipe(t).on('close', () => {
            done = true
            c()
        })
        while (true) {
            if (done && e.length === 0) break
            if (e.length === 0) {
                p = new Promise(d => c = d)
                await p
            }
            const g = e
            e = []
            for (let n of g) {
                var data = ''
                for await (let str of n) {
                    data += str.toString('utf-8')
                }
                n.resume()
                yield {data, path: String(n.path), header: n.header}
            }
        }
    }
}

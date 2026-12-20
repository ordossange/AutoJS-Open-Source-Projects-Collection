#!/usr/bin/env node
import yargs from 'yargs'
import { promises } from 'fs'
import { join } from 'path'

const { readFile, mkdir, stat, readdir } = promises

function wait(n) {
    var d
    var p = new Promise(done => d = done)
    setTimeout(d, n)
    return p
}

class GitHub {
    constructor(
        public root: string
    ) { }
    private dir(...s: string[]) {
        return join(this.root, ...s)
    }
    private async mkdir(...u) {
        let d = this.dir(...u)
        try {
            await mkdir(d)
        } catch (e) {
            //
        }
    }
    async add_user(user: string) {
        await this.mkdir(user)
    }
    async* list_repos() {
        const users = await readdir(this.dir())
        for (let user of users) {
            yield* (await readdir(this.dir(user)))
                .filter(x => !x.startsWith('.'))
                .map(x => `${user}/${x}`)
        }
    }
}

async function main(argv: any) {
    let { C, ls, isPackage, noPackage } = argv
    if (!C) throw new Error('need -C')
    let g = new GitHub(C)
    if (ls) {
        for await (let name of g.list_repos()) {
            if (isPackage) {
                try {
                    await stat(join(C, name, 'package.json'))
                    console.log(name)
                } catch (e) {
                    console.error(`Not package ${name}`)
                }
            }
            else if (noPackage) {
                try {
                    await stat(join(C, name, 'package.json'))
                } catch (e) {
                    // no package.json
                    try {
                        await stat(join(C, name, '.nopackagejson'))
                    } catch {
                        console.log(name)
                        // no .nopackagejson either
                    }
                }
            }
            else {
                console.log(name)
            }
        }
    }
    else {
        console.error(`usage: [OPTIONS]`)
    }
}

main(yargs.argv)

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
    async list_users() {
        return readdir(this.dir())
    }
}

async function main(argv: any) {
    let { C, ls } = argv
    if (!C) throw new Error('need -C')
    let g = new GitHub(C)
    if (ls) {
        for (let name of await g.list_users()) {
            try {
                await stat(join(C, name, '.repos'))
            } catch (e) {
                console.log(name)
            }
        }
    }
    else {
        console.error(`usage: [OPTIONS]`)
    }
}

main(yargs.argv)

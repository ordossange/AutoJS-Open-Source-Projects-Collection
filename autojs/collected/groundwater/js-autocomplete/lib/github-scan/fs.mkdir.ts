#!/usr/bin/env node

import yargs from 'yargs'
import { promises } from 'fs'
import { join } from 'path'

const { readFile, mkdir, stat } = promises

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
}

export async function fs_mkdir(argv: any) {
    let { C } = argv
    if (!C) throw new Error('need -C')
    let g = new GitHub(C)
    for (let u of argv._) {
        await g.add_user(u)
    }
}

if (require.main === module) {
    fs_mkdir(yargs.argv)
}

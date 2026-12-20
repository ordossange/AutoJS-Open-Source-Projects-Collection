#!/usr/bin/env node

import Octokit from '@octokit/rest'
import yargs from 'yargs'
import { join } from 'path'
import { promises } from 'fs'
const { writeFile, mkdir } = promises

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
    async add_repo(owner, repo) {
        await this.mkdir(owner, repo)
    }
}


export async function gh_tar(argv: any) {
    const {
        C
    } = argv

    if (!C) throw new Error(`Must specityf -C DIR`)

    const names = argv._
    const octokit = new Octokit({
        auth: 'token a51abe676c742da3f12c2d31f4ec0e352ba435b7'
    })
    const g = new GitHub(C)
    async function go(names) {
        const name = names.shift()
        if (!name) return
        const [owner, repo] = name.split('/')
        const link = await octokit.repos.getArchiveLink({
            owner,
            repo,
            archive_format: 'tarball',
            ref: 'master',
        })
        const { data } = link
        await g.add_repo(owner, repo)
        await writeFile(join(C, owner, repo, 'master.tar.gz'), data)
        console.error(`Wrote master.tar.gz to ${owner}/${repo}`)
        return go(names)
    }
    await wait(1 * 1000)
    return go(names)
}

if (require.main === module) {
    process.on('unhandledRejection', e => {
        throw e
    })
    gh_tar(yargs.argv)
}

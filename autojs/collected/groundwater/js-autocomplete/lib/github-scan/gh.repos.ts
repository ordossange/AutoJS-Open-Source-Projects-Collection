#!/usr/bin/env node
import Octokit from '@octokit/rest'
import yargs from 'yargs'
import mkdirp from 'mkdirp'
import { join } from 'path'
import touch from 'touch'

// function wait(n) {
//     var d
//     var p = new Promise(done => d = done)
//     setTimeout(d, n)
//     return p
// }

function P(fn) {
    let done, fail
    let p = new Promise((d, f) => (done = d, fail = f))
    fn((err, ok) => {
        if (err) return fail(err)
        done(ok)
    })
    return p
}

export async function gh_repos(argv: {start?: number, C: string, _: string[]}) {
    const {
        start = 1,
        C
    } = argv

    if (!C) throw new Error(`Must specityf -C DIR`)

    const usernames = argv._
    const octokit = new Octokit({
        auth: 'token a51abe676c742da3f12c2d31f4ec0e352ba435b7'
    })
    process.stderr.write('\n')
    async function go(usernames) {
        const username = usernames.shift()
        if (!username) return
        octokit.issues.listForRepo.endpoint.merge({ owner: 'octokit', repo: 'rest.js' })
        const opts = await octokit.repos.listForUser.endpoint.merge({
            username,
            per_page: 100,
            sort: 'updated',
            direction: 'desc',
            type: 'owner'
        })
        let data = await octokit.paginate(opts)

        // no forks
        let names = data.filter(({ fork }) => !fork).map(d => d.name)

        for (let name of names) {
            console.error(`creating ${username}/${name}`)
            await P(cb => mkdirp(join(C, username, name), cb))
        }

        await touch(join(C, username, '.repos'))

        return go(usernames)
    }
    go(usernames)
}

if (require.main === module) {
    gh_repos(yargs.argv)
}

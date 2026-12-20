#!/usr/bin/env node
import Octokit from '@octokit/rest'
import yargs from 'yargs'

function wait(n) {
    var d
    var p = new Promise(done => d = done)
    setTimeout(d, n)
    return p
}

export async function gh_user(argv: any) {
    const {
        start = 1,
        C
    } = argv

    if (!C) throw new Error(`Must specityf -C DIR`)

    const [username] = argv._
    console.log(`Scanning ${username}`)
    const octokit = new Octokit({
        auth: 'token a51abe676c742da3f12c2d31f4ec0e352ba435b7'
    })
    const opts = await octokit.users.listFollowingForUser.endpoint.merge({
        username: username,
        per_page: 100,
    })
    const data = await octokit.paginate(opts)
    for (let user of data) {
        console.log(user.login)
    }
}

if (require.main === module) {
    gh_user(yargs.argv)
}

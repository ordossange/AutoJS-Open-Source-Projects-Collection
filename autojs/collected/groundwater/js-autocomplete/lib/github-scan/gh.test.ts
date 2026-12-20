#!/usr/bin/env node
import Octokit from '@octokit/rest'
import yargs from 'yargs'
import mkdirp from 'mkdirp'
import { join } from 'path'
import touch from 'touch'

export async function gh_test(argv: any) {
    const {
        start = 1,
        C
    } = argv

    const octokit = new Octokit({
        auth: 'token a51abe676c742da3f12c2d31f4ec0e352ba435b7'
    })
    const out = await octokit.repos.listPublic()
    console.log(`Remaining`, out.headers["x-ratelimit-remaining"])
    console.log(`Reset`, Math.round((parseInt(out.headers["x-ratelimit-reset"]) - Date.now() / 1000) / 60), 'minutes')
}

if (require.main === module) {
    gh_test(yargs.argv)
}

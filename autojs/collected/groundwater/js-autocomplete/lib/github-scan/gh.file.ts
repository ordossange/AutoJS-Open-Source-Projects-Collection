#!/usr/bin/env node
import Octokit from '@octokit/rest'
import yargs from 'yargs'
import https from 'https'
import { promises, createWriteStream } from 'fs'
import { join, dirname, basename } from 'path'
import mkdirp from 'mkdirp'
import touch from 'touch'

const { readFile } = promises

function wait(n) {
    var d
    var p = new Promise(done => d = done)
    setTimeout(d, n)
    return p
}

export async function gh_file(argv: any) {
    const {
        start = 1,
        C,
        branch = 'master',
        path = 'package.json',
    } = argv

    if (!C) throw new Error(`Must specityf -C DIR`)

    const repos = argv._

    async function download(repos) {
        const repo = repos.shift()
        if (!repo) return

        console.error(`Scanning ${repo}`)

        const octokit = new Octokit({
            auth: 'token a51abe676c742da3f12c2d31f4ec0e352ba435b7'
        })
        let base = join(C, repo, path)
        let dir = dirname(base)
        let pat = basename(base)
        var i = start
        let r = https.request({
            hostname: 'raw.githubusercontent.com',
            path: `/${repo}/${branch}/${path}`
        }, async res => {
            if (res.statusCode !== 200) {
                console.error(`No package.json in ${repo}`)
                mkdirp(dir, async e => {
                    await touch(`${dir}/.nopackagejson`)
                })
                // res.pipe(process.stderr)
                // throw new Error(res.statusMessage)
                return download(repos)
            }
            console.error(`Making ${dir}`)
            console.error(`Saving ${pat}`)
            mkdirp(dir, e => {
                if (e) throw e
                res.pipe(createWriteStream(base))
                    .on('close', () => download(repos))
            })
        }).end()
    }
    download(repos)
    // console.error(r)
}

if (require.main === module) {
    gh_file(yargs.argv)
}

// https://raw.githubusercontent.com/octokit/octokit.rb/master/README.md

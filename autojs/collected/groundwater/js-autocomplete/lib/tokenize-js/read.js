const prettyJs = require('pretty-js')
const argv = require('yargs').argv
const { readFile } = require('fs').promises
async function main() {
    const codes = JSON.parse(await readFile(argv.encoding, 'utf-8'))
    const rev = {}
    for (let key of Object.keys(codes)) {
        rev[codes[key]] = key
    }
    const jsons = await readFile(argv.jsons, 'utf-8')
    const {
        pick,
    } = argv
    const enc = JSON.parse(jsons.split('\n')[parseInt(pick)])
    const out = []
    for (let e of enc) {
        out.push(rev[e])
    }
    // process.stdout.write('\n')
    console.log(prettyJs(out.join(' ')))
}
main()
